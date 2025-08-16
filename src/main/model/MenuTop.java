package main.model;

import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import main.controller.RegisterController;
import main.lib.PageLib;

public class MenuTop {
	protected BorderPane bp = new BorderPane();
	protected MenuBar menu;
	protected Menu actionMenu;
	protected MenuItem homeMenu, cartMenu, logOutMenu;
	Stage primaryStage;

	public MenuTop() {
	}

	public void menuTopUser() {
		initialization();
		setLayout();
		eventHandler();
		logOut();
	}

	public void menuTopAdmin() {
		menu = new MenuBar();
		actionMenu = new Menu("Action");
		logOutMenu = new MenuItem("Log Out");
		menu.getMenus().add(actionMenu);
		actionMenu.getItems().add(logOutMenu);
		bp.setTop(menu);
		logOut();
	}

	protected void initialization() {
		menu = new MenuBar();
		actionMenu = new Menu("Action");
		homeMenu = new MenuItem("Home");
		cartMenu = new MenuItem("Cart");
		logOutMenu = new MenuItem("Log Out");
		menu.getMenus().add(actionMenu);
		actionMenu.getItems().addAll(homeMenu, cartMenu, logOutMenu);
	}

	protected void setLayout() {
		bp.setTop(menu);

	}

	protected void eventHandler() {
		homeMenu.setOnAction(e -> {
			PageLib pageLib = PageLib.getInstance((Stage) menu.getScene().getWindow());
			pageLib.showHomeUserView();
		});

		cartMenu.setOnAction(e -> {
			PageLib pageLib = PageLib.getInstance((Stage) menu.getScene().getWindow());
			pageLib.showCartView();
		});
	}

	protected void logOut() {
		logOutMenu.setOnAction(e -> {
			Alert alert = new Alert(AlertType.CONFIRMATION);
			alert.setTitle("Confirmation");
			alert.setHeaderText("Confirmation");
			alert.setContentText("Are you sure want to log out? This will end your session.");
			alert.showAndWait();
			PageLib pageLib = PageLib.getInstance((Stage) menu.getScene().getWindow());
			pageLib.showLoginView();
		});
	}

}
