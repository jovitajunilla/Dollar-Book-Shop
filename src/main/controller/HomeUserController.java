package main.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TableView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import jfxtras.labs.scene.control.window.CloseIcon;
import jfxtras.labs.scene.control.window.Window;
import javafx.scene.control.Alert.AlertType;
import main.connect.Connect;
import main.model.Products;
import main.model.Users;
import main.view.HomeUserView;

public class HomeUserController {
	Connect connect = Connect.getInstance();
	Connection connect2 = Connect.getConnection();
	Users user = LoginController.getCurrentUser();
	private Label pageTitle;
	private TableView<Products> listProduct;
	private Button addToCartBtn;
	private ArrayList<Products> arrayListProduct;
	private Window window;
	private VBox addToCartPopUp;
	private FlowPane f1, f2, f3;
	private Label titleAddToCart, name, genre, price, nameFill, genreFill, priceFill;
	private Button add;
	private Spinner<Integer> quantity;

	public HomeUserController(HomeUserView hv) {
		this.pageTitle = hv.getPageTitle();
		this.listProduct = hv.getListProduct();
		this.arrayListProduct = hv.getArrayListProduct();
		this.addToCartBtn = hv.getAddToCartBtn();
		this.addToCartPopUp = hv.getAddToCartPopUp();
		editPageTitle();
		loadRoomData();
		addToCartBtn();
	}

	private void addToCartBtn() {
	    addToCartBtn.setOnAction(e -> {
	        Products selectedProduct = listProduct.getSelectionModel().getSelectedItem();
	        if (selectedProduct == null) {
	            alert("You need to select one product");
	        } else {
	        	Stage stage = new Stage();
	            StackPane stackPane = new StackPane();
	            addToCartPopUp = new VBox();
	            addToCartPopUp.setPrefSize(400, 300);
	            addToCartPopUp.setStyle("-fx-background-color: white; -fx-padding: 20; -fx-spacing: 10;");

	            titleAddToCart = new Label("Add to Cart");
	            name = new Label("Name: ");
	            genre = new Label("Genre: ");
	            price = new Label("Price: ");
	            nameFill = new Label(selectedProduct.getName());
	            genreFill = new Label(selectedProduct.getGenre());
	            priceFill = new Label(String.valueOf(selectedProduct.getPrice()));
	            quantity = new Spinner<>(0, selectedProduct.getStock(), 0, 1);
	            f1 = new FlowPane(name, nameFill);
	            f2 = new FlowPane(genre, genreFill);
	            f3 = new FlowPane(price, priceFill);
	            add = new Button("Add");

	            addToCartPopUp.getChildren().addAll(titleAddToCart, f1, f2, f3, quantity, add);
	            addToCartPopUp.setStyle("-fx-background-color: #7BA0B7; -fx-padding: 20; -fx-spacing: 10;");

	            window = new Window("Add to Cart");
	            window.setResizableWindow(false);
	            window.getContentPane().getChildren().add(addToCartPopUp);
	            CloseIcon close = new CloseIcon(window);
	    		window.getRightIcons().add(close);
	    		close.setOnAction(new EventHandler<ActionEvent>() {
	    			
	    			@Override
	    			public void handle(ActionEvent event) {
	    				// TODO Auto-generated method stub
	    				stage.close();
	    			}
	    		});

	            add.setOnAction(ev -> {
	                if (quantity.getValue() == 0) {
	                    alert("Quantity must be more than 0");
	                    return;
	                }

	                String query = "SELECT * FROM Carts WHERE UserID LIKE ? AND ProductID LIKE ?";
	                try (PreparedStatement p = connect2.prepareStatement(query)) {
	                    p.setString(1, user.getUserID());
	                    p.setString(2, selectedProduct.getProductID());
	                    ResultSet rs = p.executeQuery();

	                    if (rs.next()) {
	                        String query2 = "UPDATE Carts SET Quantity =? WHERE UserID LIKE ? AND ProductID LIKE ?";
	                        try (PreparedStatement p2 = connect2.prepareStatement(query2)) {
	                            p2.setInt(1, quantity.getValue());
	                            p2.setString(2, user.getUserID());
	                            p2.setString(3, selectedProduct.getProductID());
	                            p2.executeUpdate();
	                            alertInformation("Product updated successfully");
	                            stage.close();
	                        } catch (Exception e2) {
	                            e2.printStackTrace();
	                        }
	                    } else {
	                        String query3 = "INSERT INTO Carts (UserID, ProductID, Quantity) VALUES (?,?,?)";
	                        try (PreparedStatement p3 = connect2.prepareStatement(query3)) {
	                            p3.setString(1, user.getUserID());
	                            p3.setString(2, selectedProduct.getProductID());
	                            p3.setInt(3, quantity.getValue());
	                            p3.executeUpdate();
	                            alertInformation("Product added successfully");
	                            stage.close();
	                        } catch (Exception e3) {
	                            e3.printStackTrace();
	                        }
	                    }
	                } catch (Exception event) {
	                    event.printStackTrace();
	                }
	                stackPane.getChildren().clear();
	            });
	            stackPane.getChildren().add(window);
	            stage.initStyle(StageStyle.UNDECORATED);
	            stage.initModality(Modality.WINDOW_MODAL);
	            stage.setScene(new Scene(stackPane, 400, 300));
	            stage.show();
	        }
	    });
	}

	public void loadRoomData() {
		listProduct.getItems().clear();
		ArrayList<Products> list = listProduct();
		listProduct.getItems().addAll(list);
	}

	private ArrayList<Products> listProduct() {
		arrayListProduct.clear();
		connect.rs = null;
		String query = "SELECT * FROM Products";
		try {
			connect.rs = connect.execQuery(query);
			while (connect.rs.next()) {
				Products product = new Products(connect.rs.getString("ProductID"), connect.rs.getString("Name"),
						connect.rs.getString("Genre"), connect.rs.getInt("Stock"), connect.rs.getInt("Price"));
				arrayListProduct.add(product);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return arrayListProduct;
	}

	private void editPageTitle() {
		if (user != null) {
			pageTitle.setText("Hello, " + user.getUsername());

		} else {
			System.out.println("page title is null");
		}
	}

	public void alert(String text) {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setTitle("Warning");
		alert.setHeaderText("Warning");
		alert.setContentText(text);
		alert.showAndWait();
	}

	public void alertInformation(String text) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Warning");
		alert.setHeaderText("Warning");
		alert.setContentText(text);
		alert.showAndWait();
	}

}
