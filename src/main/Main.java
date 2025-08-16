package main;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.lib.PageLib;
import main.view.LoginView;

public class Main extends Application {

	public static void main(String[] args) {
		launch(args);

	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		PageLib pageLib = PageLib.getInstance(primaryStage);
		pageLib.showLoginView();
		primaryStage.setTitle("Dollar Book Shop");

	}

}
