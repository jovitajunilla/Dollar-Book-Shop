package main.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import main.connect.Connect;
import main.lib.PageLib;
import main.model.Users;
import main.view.HomeUserView;
import main.view.LoginView;
import main.view.RegisterView;

public class LoginController {
	private Button signInBtn;
	private Label registerLbl;
	private TextField emailTF;
	private PasswordField passwordPF;
	HomeUserView hv;
	RegisterView rv;
	Connection connect = Connect.getConnection();
	PreparedStatement prepareStatement;
	private static Users currentUser = null;

	public LoginController(LoginView lv) {
		super();
		this.signInBtn = lv.getSignInButton();
		this.registerLbl = lv.getRegisterLabel();
		this.emailTF = lv.getEmailTF();
		this.passwordPF = lv.getPasswordPF();
		this.hv = new HomeUserView();
		this.rv = new RegisterView();
		signInBtn.setOnAction(e -> {
			signInBtn();
		});
		registerLbl.setOnMouseClicked(e -> {
			registerLbl();
		});
	}

	public void signInBtn() {
		if (checkConstraint()) {
			String query = "SELECT * FROM Users WHERE email = ? AND password = ? ;";
			try (PreparedStatement p = connect.prepareStatement(query)) {
				p.setString(1, emailTF.getText());
				p.setString(2, passwordPF.getText());
				try (ResultSet rs = p.executeQuery()) {
					if (rs.next()) {
						currentUser = new Users(
								rs.getString("UserID"), 
								rs.getString("Email"), 
								rs.getString("Username"),
								rs.getString("Password"), 
								rs.getString("DOB"), 
								rs.getString("Role"));
						if (currentUser.getRole().equals("user")) {
							PageLib pageLib = PageLib.getInstance((Stage) signInBtn.getScene().getWindow());
							pageLib.showHomeUserView();
						}if(currentUser.getRole().equals("admin")) {
							PageLib pageLib = PageLib.getInstance((Stage) signInBtn.getScene().getWindow());
							pageLib.showHomeAdminView();
						}
					}else {
						alert("Wrong email or password! Please try again!");
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	public void registerLbl() {
		PageLib pageLib = PageLib.getInstance((Stage) registerLbl.getScene().getWindow());
		pageLib.showRegisterView();
	}

	public boolean checkConstraint() {
		if (!emailTF.getText().contains("@")) {
			alert("Invalid credentials!");
			return false;
		} else if (emailTF.getText().isEmpty()) {
			alert("Invalid credentials!");
			return false;
		} else if (passwordPF.getText().isEmpty()) {
			alert("Invalid credentials!");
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
	
	 public static void setCurrentAdmin(Users user) {
	        currentUser = user;
	    }

	    public static Users getCurrentUser() {
	        return currentUser;
	    }
	

}
