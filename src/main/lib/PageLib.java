package main.lib;

import javafx.scene.Scene;
import javafx.stage.Stage;
import main.controller.CartController;
import main.controller.HomeAdminController;
import main.controller.HomeUserController;
import main.controller.LoginController;
import main.controller.RegisterController;
import main.model.Users;
import main.view.CartView;
import main.view.HomeAdminView;
import main.view.HomeUserView;
import main.view.LoginView;
import main.view.RegisterView;

public class PageLib {
private static PageLib instance;
private Stage stage;

	public PageLib(Stage stage) {
	this.stage = stage;
	}
	
	public static PageLib getInstance(Stage stage) {
		if(instance == null) {
			instance = new PageLib(stage);
		}return instance;
	}
	
	public void showLoginView() {
		LoginView loginView = new LoginView();
		new LoginController(loginView);
		Scene scene = loginView.loginScene();
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
	}
	
	public void showRegisterView() {
		RegisterView registerView = new RegisterView();
		new RegisterController(registerView);
		Scene scene = registerView.registerScene();
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
	}
	
	public void showHomeUserView() {
		HomeUserView homeUserView = new HomeUserView();
		new HomeUserController(homeUserView);
		Scene scene = homeUserView.homeUserScene();
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		
	}
	
	public void showHomeAdminView() {
		HomeAdminView homeAdminView = new HomeAdminView();
		new HomeAdminController(homeAdminView);
		Scene scene = homeAdminView.homeAdminScene();
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		
	}
	
	public void showCartView() {
		CartView cartView = new CartView();
		new CartController(cartView);
		Scene scene = cartView.cartScene();
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		
	}

}
