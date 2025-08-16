package main.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.time.Period;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import main.connect.Connect;
import main.lib.PageLib;
import main.model.Users;
import main.view.RegisterView;

public class RegisterController {
	Connect connect1 = Connect.getInstance();
	Connection connect2 = Connect.getConnection();
	RegisterView rv;
	private Label loginLbl;
	private Button signUpBtn;
	private TextField emailTF, usernameTF;
	private PasswordField passwordPF, confirmPasswordPF;
	private DatePicker dateOfBirthDP;
	private String userID, role = "user";

	public RegisterController(RegisterView rv) {
		this.rv = rv;
		this.loginLbl = rv.getLoginLbl();
		this.signUpBtn = rv.getSignUpButton();
		this.emailTF = rv.getEmailTF();
		this.usernameTF = rv.getUsernameTF();
		this.passwordPF = rv.getPasswordPF();
		this.confirmPasswordPF = rv.getConfirmPasswordPF();
		this.dateOfBirthDP = rv.getDateOfBirthDP();

		loginLbl.setOnMouseClicked(e -> loginLbl());
		signUpBtn.setOnAction(e -> signUpBtn());
	}

	private void loginLbl() {
		PageLib pageLib = PageLib.getInstance((Stage) loginLbl.getScene().getWindow());
		pageLib.showLoginView();
	}

	private void signUpBtn() {
		if (checkConstraint()) {
			generateID();
			addUser();
			PageLib pageLib = PageLib.getInstance((Stage) loginLbl.getScene().getWindow());
			pageLib.showLoginView();
		}
	}

	private void addUser() {
		String query = "INSERT INTO Users (UserID, Email, Username, Password, DOB, Role) VALUES (?,?,?,?,?,?);";
		try (PreparedStatement p = connect2.prepareStatement(query)) {
			p.setString(1, userID);
			p.setString(2, emailTF.getText());
			p.setString(3, usernameTF.getText());
			p.setString(4, passwordPF.getText());
			p.setString(5, String.valueOf(dateOfBirthDP.getValue()));
			p.setString(6, role);
			p.executeUpdate();
			alertSuccess("Succesfully registered a new account!");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void generateID() {
		try {
			String query = "SELECT COUNT(*) as userCount FROM Users";
			connect1.execQuery(query);
			int userCount = 0;
			if (connect1.rs.next()) {
				userCount = connect1.rs.getInt("userCount");
			}
			userCount++;
			userID = String.format("US%03d", userCount);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private boolean checkConstraint() {
		if (emailTF.getText().isEmpty() && usernameTF.getText().isEmpty() && passwordPF.getText().isEmpty()
				&& confirmPasswordPF.getText().isEmpty() && dateOfBirthDP.getValue() == null) {
			alert("All fields must be filled!");
			return false;
		} else if (emailTF.getText().isEmpty()) {
			alert("Email must be filled!");
			return false;
		} else if (!emailTF.getText().contains("@")) {
			alert("Email must contain \"@\" in it");
			return false;
		} else if (!emailUnique()) {
			alert("Email must be unique!");
			return false;
		} else if (usernameTF.getText().isEmpty()) {
			alert("Username must be filled!");
			return false;
		} else if (usernameTF.getText().length() <= 5) {
			alert("Username length must be more than 5 characters");
			return false;
		} else if (!nameUnique()) {
			alert("Username must be unique!");
			return false;
		} else if (passwordPF.getText().isEmpty()) {
			alert("Password must be filled!");
			return false;
		} else if (passwordPF.getText().length() <= 8) {
			alert("Password length must be more than 8 characters");
			return false;
		} else if (!isAlphanumeric(passwordPF.getText())) {
			alert("Password must be alphanumeric");
			return false;
		} else if (confirmPasswordPF.getText().isEmpty()) {
			alert("Confirm Password must be filled!");
			return false;
		} else if (!confirmPasswordPF.getText().equals(passwordPF.getText())) {
			alert("Confirm Password must be the same as Password");
			return false;
		} else if (dateOfBirthDP.getValue() == null) {
			alert("Date Of Birth must be filled!");
			return false;
		} else if (Period.between(dateOfBirthDP.getValue(), LocalDate.now()).getYears() <= 18) {
			alert("Age must be more than 18 years old");
			return false;
		}
		return true;
	}

	public void alert(String text) {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setTitle("Warning");
		alert.setHeaderText("Warning");
		alert.setContentText(text);
		alert.showAndWait();
	}
	
	public void alertSuccess(String text) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Success");
		alert.setHeaderText("Success");
		alert.setContentText(text);
		alert.showAndWait();
	}

	public boolean isAlphanumeric(String password) {
		boolean alpha = false;
		boolean number = false;
		for (int i = 0; i < password.length(); i++) {
			char a = password.charAt(i);
			if (Character.isAlphabetic(a)) {
				alpha = true;
			} else if (Character.isDigit(a)) {
				number = true;
			} else {
				return false;
			}
		}
		return alpha && number;
	}

	public boolean nameUnique() {
		String query = "SELECT Username FROM Users";
		try {
			connect1.execQuery(query);
			while (connect1.rs.next()) {
				if (connect1.rs.getString("Username").equals(usernameTF.getText())) {
					return false;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	}

	public boolean emailUnique() {
		String query = "SELECT Email FROM Users";
		try {
			connect1.execQuery(query);
			while (connect1.rs.next()) {
				if (connect1.rs.getString("Email").equals(emailTF.getText())) {
					return false;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	}

}
