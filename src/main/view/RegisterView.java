package main.view;

import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class RegisterView {
	BorderPane bp = new BorderPane();
	GridPane gp = new GridPane();
	private Label registerLbl, emailLbl, usernameLbl, passwordLbl, confirmPasswordLbl, dateOfBirthLbl, loginLbl;
	private TextField emailTF, usernameTF;
	private PasswordField passwordPF, confirmPasswordPF;
	private DatePicker dateOfBirthDP;
	private Button signUpBtn;
	Stage stage;

	public RegisterView() {
		initialization();
		setLayout();
		setComponentStyle();
	}


	private void initialization() {
		registerLbl = new Label("Register");
		emailLbl = new Label("Email");
		usernameLbl = new Label("Username");
		passwordLbl = new Label("Password");
		confirmPasswordLbl = new Label("Confirm Password");
		dateOfBirthLbl = new Label("Date of Birth");
		emailTF = new TextField();
		emailTF.setPromptText("Email Address");
		usernameTF = new TextField();
		usernameTF.setPromptText("Username");
		passwordPF = new PasswordField();
		passwordPF.setPromptText("Password");
		confirmPasswordPF = new PasswordField();
		confirmPasswordPF.setPromptText("Confirm Password");
		dateOfBirthDP = new DatePicker();
		signUpBtn = new Button("Sign Up");
		loginLbl = new Label("Already have an account? Login here!");

	}
	
	private void setComponentStyle() {
		registerLbl.setStyle("-fx-font-size: 40px; -fx-font-weight: bold;");
		emailLbl.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		usernameLbl.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		passwordLbl.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		confirmPasswordLbl.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		dateOfBirthLbl.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		loginLbl.setStyle("-fx-font-size: 12px; -fx-text-fill: blue; -fx-font-weight: bold;");
		signUpBtn.setStyle("-fx-background-color: #00bcd4;");
		signUpBtn.setPrefWidth(250);
	}

	private void setLayout() {
		gp.add(registerLbl, 0,1 );
		gp.add(emailLbl, 0,2 );
		gp.add(emailTF, 0,3 );
		gp.add(usernameLbl, 0,4 );
		gp.add(usernameTF, 0,5 );
		gp.add(passwordLbl, 0,6 );
		gp.add(passwordPF, 0,7 );
		gp.add(confirmPasswordLbl, 0,8 );
		gp.add(confirmPasswordPF, 0,9 );
		gp.add(dateOfBirthLbl, 0,10 );
		gp.add(dateOfBirthDP, 0,11);
		gp.add(signUpBtn, 0,12);
		gp.add(loginLbl, 0,13);
		gp.setAlignment(Pos.CENTER);
		gp.setHalignment(registerLbl, HPos.CENTER);
		gp.setHalignment(loginLbl, HPos.CENTER);
		gp.setVgap(10);
		bp.setCenter(gp);
		
	}
	
	

	public TextField getEmailTF() {
		return emailTF;
	}


	public TextField getUsernameTF() {
		return usernameTF;
	}


	public PasswordField getPasswordPF() {
		return passwordPF;
	}


	public PasswordField getConfirmPasswordPF() {
		return confirmPasswordPF;
	}


	public DatePicker getDateOfBirthDP() {
		return dateOfBirthDP;
	}


	public Button getSignUpButton() {
		return signUpBtn;
	}
	
	public Label getLoginLbl() {
		return loginLbl;
	}
	
	public Scene registerScene() {
		return new Scene(bp, 1200, 700);
	}

}
