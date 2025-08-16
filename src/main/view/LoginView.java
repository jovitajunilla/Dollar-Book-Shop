package main.view;

import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import main.controller.LoginController;

public class LoginView {
	BorderPane bp = new BorderPane();
	GridPane gp = new GridPane();
	private Label loginLbl, emailLbl, passwordLbl, registerLbl;
	private TextField emailTF;
	private PasswordField passwordPF;
	private Button signInBtn;

	public LoginView() {
		initialization();
		setLayout();
		setComponentStyle();

	}

	public void initialization() {
		loginLbl = new Label("Login");
		emailLbl = new Label("Email");
		passwordLbl = new Label("Password");
		emailTF = new TextField();
		emailTF.setPromptText("Email address");
		passwordPF = new PasswordField();
		passwordPF.setPromptText("Password");
		signInBtn = new Button("Sign In");
		registerLbl = new Label("Don't have an account? Register here!");
	}

	public void setComponentStyle() {
		loginLbl.setStyle("-fx-font-size: 40px; -fx-font-weight: bold;");
		emailLbl.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
		passwordLbl.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");
		registerLbl.setStyle("-fx-font-size: 12px; -fx-text-fill: blue; -fx-font-weight: bold;");
		signInBtn.setStyle("-fx-background-color: #00bcd4; -fx-cursor: hand;");
		signInBtn.setPrefWidth(250);

	}

	public void setLayout() {
		gp.add(loginLbl, 0, 0);
		gp.add(emailLbl, 0, 1);
		gp.add(emailTF, 0, 2);
		gp.add(passwordLbl, 0, 3);
		gp.add(passwordPF, 0, 4);
		gp.add(signInBtn, 0, 5);
		gp.add(registerLbl, 0, 6);
		gp.setAlignment(Pos.CENTER);
		gp.setHalignment(loginLbl, HPos.CENTER);
		gp.setHalignment(registerLbl, HPos.CENTER);
		gp.setVgap(10);
		bp.setCenter(gp);
	}

	public PasswordField getPasswordPF() {
		return passwordPF;
	}

	public TextField getEmailTF() {
		return emailTF;
	}

	public Button getSignInButton() {
		return signInBtn;
	}

	public Label getRegisterLabel() {
		return registerLbl;
	}

	public Scene loginScene() {
		return new Scene(bp, 1200, 700);
	}

}
