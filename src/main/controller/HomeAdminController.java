package main.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import main.connect.Connect;
import main.model.Products;
import main.model.Users;
import main.view.HomeAdminView;

public class HomeAdminController {
	Connect connect = Connect.getInstance();
	Connection connect2 = Connect.getConnection();
	Users user = LoginController.getCurrentUser();
	private Label pageTitle;
	private TableView<Products> listProduct;
	private ArrayList<Products> arrayListProduct;
	private TextField nameTF, genreTF, priceTF;
	private Spinner<Integer> stockSP;
	private Button deleteBtn, addBtn, updateBtn;
	private String ProductID;

	public HomeAdminController(HomeAdminView hv) {
		this.pageTitle = hv.getPageTitle();
		this.listProduct = hv.getListProduct();
		this.arrayListProduct = hv.getArrayListProduct();
		this.nameTF = hv.getNameTF();
		this.genreTF = hv.getGenreTF();
		this.priceTF = hv.getPriceTF();
		this.stockSP = hv.getStockSP();
		this.deleteBtn = hv.getDeleteBtn();
		this.addBtn = hv.getAddBtn();
		this.updateBtn = hv.getUpdateBtn();
		editPageTitle();
		loadRoomData();
		eventHandler();
	}

	private void eventHandler() {
		listProduct.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
			if (newValue != null) {
				String query = "SELECT * FROM Products WHERE ProductID LIKE ?";
				try (PreparedStatement p = connect2.prepareStatement(query)) {
					p.setString(1, newValue.getProductID());
					ResultSet rs = p.executeQuery();
					if (rs.next()) {
						nameTF.setText(rs.getString("Name"));
						genreTF.setText(rs.getString("Genre"));
						priceTF.setText(rs.getString("Price"));
						stockSP.setValueFactory(
								new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 1000, newValue.getStock()));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		
		addBtn.setOnAction(e -> {
			if (checkConstraint()) {
				String query = "INSERT INTO Products (ProductID, Name, Genre, Stock, Price) VALUES (?,?,?,?,?)";
				try (PreparedStatement p = connect2.prepareStatement(query)) {
					generateID();
					p.setString(1, ProductID);
					p.setString(2, nameTF.getText());
					p.setString(3, genreTF.getText());
					p.setInt(4, stockSP.getValue());
					p.setInt(5, Integer.valueOf(priceTF.getText()));
					p.executeUpdate();
					alertInformation("Product added successfully!");
					loadRoomData();
				} catch (Exception e3) {
					e3.printStackTrace();
				}
			}
		});

		deleteBtn.setOnAction(e -> {
			Products selectedProduct = listProduct.getSelectionModel().getSelectedItem();
			if (selectedProduct == null) {
				alert("You need to select one product");
			} else {
				// DELETE DARI CARTS
				String query2 = "DELETE FROM Carts WHERE ProductID LIKE ?";
				try (PreparedStatement p = connect2.prepareStatement(query2)) {
					p.setString(1, selectedProduct.getProductID());
					p.executeUpdate();
				} catch (Exception e2) {
					e2.printStackTrace();
				}
				// DELETE DARI PRODUCTS
				String query = "DELETE FROM Products WHERE ProductID LIKE ?";
				try (PreparedStatement p = connect2.prepareStatement(query)) {
					p.setString(1, selectedProduct.getProductID());
					p.executeUpdate();
				} catch (Exception e2) {
					e2.printStackTrace();
				}
				alertInformation("Product deleted!");
				loadRoomData();
			}
		});

		updateBtn.setOnAction(e -> {
			Products selectedProduct = listProduct.getSelectionModel().getSelectedItem();
			if (selectedProduct == null) {
				alert("You need to select one product");
			} else {
				if (checkConstraint()) {
					String query = "UPDATE Products SET Name =?, Genre =?, Stock = ? ,Price = ? WHERE ProductID LIKE ?";
					try (PreparedStatement p = connect2.prepareStatement(query)) {
						p.setString(1, nameTF.getText());
						p.setString(2, genreTF.getText());
						p.setInt(3, stockSP.getValue());
						p.setInt(4, Integer.valueOf(priceTF.getText()));
						p.setString(5, selectedProduct.getProductID());
						p.executeUpdate();
						alertInformation("Product updated successfully!");
						loadRoomData();
					} catch (Exception e3) {
						e3.printStackTrace();
					}
				}
			}
		});
	}

	private void generateID() {
		try {
			String query = "SELECT ProductID FROM Products ORDER BY ProductID DESC LIMIT 1";
			connect.execQuery(query);
			if (connect.rs.next()) {
				String lastProductID = connect.rs.getString("ProductID");
	            int productCount = Integer.parseInt(lastProductID.substring(2));
	            productCount++;
	            ProductID = String.format("PD%03d", productCount);
	            System.out.println(ProductID);
			}else {
				ProductID = "PD001";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private boolean checkConstraint() {
		if (nameTF.getText().isEmpty()) {
			alert("Name must be filled!");
			return false;
		} else if (genreTF.getText().isEmpty()) {
			alert("Genre must be filled!");
			return false;
		} else if (stockSP.getValue() == 0) {
			alert("Stock must be more than 0");
			return false;
		} else if (priceTF.getText().isEmpty()) {
			alert("Price must be filled!");
			return false;
		} else if (Integer.valueOf(priceTF.getText())==0) {
			alert("Price must be more than 0!");
			return false;
		} else if (!isNumeric()) {
			alert("Price must be numbers!");
			return false;
		}
		return true;

	}

	private boolean isNumeric() {
		boolean number = false;
		for (int i = 0; i < priceTF.getLength(); i++) {
			char a = priceTF.getText().charAt(i);
			if (Character.isDigit(a)) {
				number = true;
			} else {
				return false;
			}
		}
		return number;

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
			pageTitle.setText("Welcome Back, " + user.getUsername());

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
