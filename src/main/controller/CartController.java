package main.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.SelectionModel;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import main.connect.Connect;
import main.model.Carts;
import main.model.Users;
import main.view.CartView;

public class CartController {
	Connect connect = Connect.getInstance();
	Connection connect2 = Connect.getConnection();
	Users user = LoginController.getCurrentUser();
	private Label pageTitle;
	private Button removeBtn, checkoutBtn, updateBtn;
	private Spinner<Integer> quantity;
	private ArrayList<Carts> arrayListCart;
	private TableView<Carts> listCart;
	private String transactionID;

	public CartController(CartView cv) {
		this.pageTitle = cv.getPageTitle();
		this.removeBtn = cv.getRemoveBtn();
		this.checkoutBtn = cv.getCheckoutBtn();
		this.updateBtn = cv.getUpdateBtn();
		this.quantity = cv.getQuantity();
		this.arrayListCart = cv.getArrayListCart();
		this.listCart = cv.getListCart();
		editPageTitle();
		loadRoomData();
		eventHandler();
	}

	private void eventHandler() {
		listCart.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
			if (newValue != null) {
				quantity.getValueFactory().setValue(newValue.getQuantity());
				String query = "SELECT Stock FROM Products WHERE ProductID LIKE ?";
				try (PreparedStatement p = connect2.prepareStatement(query)) {
					p.setString(1, newValue.getProductID());
					ResultSet rs = p.executeQuery();
					if (rs.next()) {
						int stock = rs.getInt("Stock");
						quantity.setValueFactory(
								new SpinnerValueFactory.IntegerSpinnerValueFactory(0, stock, newValue.getQuantity()));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});

		removeBtn.setOnAction(e -> {
			Carts selectedCarts = listCart.getSelectionModel().getSelectedItem();
			if (selectedCarts == null) {
				alert("You need to select one product");
			} else {
				String query = "DELETE FROM Carts WHERE UserID LIKE ? AND ProductID LIKE ?";
				try (PreparedStatement p = connect2.prepareStatement(query)) {
					p.setString(1, user.getUserID());
					p.setString(2, selectedCarts.getProductID());
					p.executeUpdate();
					alertInformation("Product deleted successfully");
					loadRoomData();
				} catch (Exception e2) {
					e2.printStackTrace();
				}
			}
		});

		checkoutBtn.setOnAction(e -> {
			Carts selectedCarts = listCart.getSelectionModel().getSelectedItem();
			if (selectedCarts == null) {
				alert("You need to select one product");
			} else {
				generateTransactionID();
				//TRANSACTION HEADER
				String query = "INSERT INTO Transaction_Headers (TransactionID, UserID, TransactionDate) VALUES (?,?,?)";
				try(PreparedStatement p = connect2.prepareStatement(query)){
					p.setString(1, transactionID);
					p.setString(2, user.getUserID());
					p.setString(3, String.valueOf(LocalDate.now()));
					p.executeUpdate();
				}catch (Exception e3) {
					e3.printStackTrace();
				}
				
				//TRANSACTION DETAIL
				String query2 = "INSERT INTO Transaction_Details (TransactionID, ProductID, Quantity) VALUES (?,?,?)";
				try(PreparedStatement p = connect2.prepareStatement(query2)){
					p.setString(1, transactionID);
					p.setString(2, selectedCarts.getProductID());
					p.setInt(3, selectedCarts.getQuantity());
					p.executeUpdate();
				}catch (Exception e3) {
					e3.printStackTrace();
				}
				
				//UPDATE STOCK
				String query3 = "UPDATE Products SET Stock = Stock-? WHERE ProductID LIKE ?";
				try(PreparedStatement p = connect2.prepareStatement(query3)){
					p.setInt(1, selectedCarts.getQuantity());
					p.setString(2, selectedCarts.getProductID());
					p.executeUpdate();
				}catch (Exception e3) {
					e3.printStackTrace();
				}
				
				//DELETE CARTS ROW
				String query4 = "DELETE FROM Carts WHERE UserID LIKE ? AND ProductID LIKE ?";
				try(PreparedStatement p = connect2.prepareStatement(query4)){
					p.setString(1, user.getUserID());
					p.setString(2, selectedCarts.getProductID());
					p.executeUpdate();
				}catch (Exception e3) {
					e3.printStackTrace();
				}
				
				alertInformation("Checkout Successfull!");
				loadRoomData();
			}
		});

		updateBtn.setOnAction(e -> {
			Carts selectedCarts = listCart.getSelectionModel().getSelectedItem();
			if (selectedCarts == null) {
				alert("You need to select one product");
			} else {
				if (quantity.getValue() == 0) {
					alert("Quantity must be more than 0");
					return;
				}
				String query2 = "UPDATE Carts SET Quantity =? WHERE UserID LIKE ? AND ProductID LIKE ?";
				try (PreparedStatement p2 = connect2.prepareStatement(query2)) {
					p2.setInt(1, quantity.getValue());
					p2.setString(2, user.getUserID());
					p2.setString(3, selectedCarts.getProductID());
					p2.executeUpdate();
					alertInformation("Product updated successfully");
					loadRoomData();
				} catch (Exception e2) {
					e2.printStackTrace();
				}
			}
		});

	}

	public void loadRoomData() {
		listCart.getItems().clear();
		ArrayList<Carts> list = listCart();
		listCart.getItems().addAll(list);
	}

	private ArrayList<Carts> listCart() {
		arrayListCart.clear();
		connect.rs = null;
		String query = "SELECT c.ProductID,Name,Genre,Price,c.Quantity,(c.Quantity*Price) AS Total FROM Carts c LEFT JOIN Products p ON p.ProductID = c.ProductID  WHERE UserID LIKE ? ";
		try (PreparedStatement p = connect2.prepareStatement(query)) {
			p.setString(1, user.getUserID());
			ResultSet rs = p.executeQuery();
			while (rs.next()) {
				Carts cart = new Carts(rs.getString("ProductID"), rs.getString("Name"), rs.getString("Genre"),
						rs.getInt("Price"), rs.getInt("Quantity"), rs.getInt("Total"));
				arrayListCart.add(cart);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return arrayListCart;
	}

	private void generateTransactionID() {
		try {
			String query = "SELECT COUNT(*) as transactionCount FROM Transaction_Headers";
			connect.execQuery(query);
			int tCount = 0;
			if (connect.rs.next()) {
				tCount = connect.rs.getInt("transactionCount");
			}
			tCount++;
			transactionID = String.format("TR%03d", tCount);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void editPageTitle() {
		if (user != null) {
			pageTitle.setText(user.getUsername() + "'s Cart");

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
