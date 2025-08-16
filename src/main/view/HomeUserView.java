package main.view;

import java.util.ArrayList;

import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import main.model.MenuTop;
import main.model.Products;

public class HomeUserView extends MenuTop {
	private TableView<Products> listProduct;
	private TableColumn<Products, String> idColumn;
	private TableColumn<Products, String> nameColumn;
	private TableColumn<Products, String> genreColumn;
	private TableColumn<Products, Integer> stockColumn;
	private TableColumn<Products, Integer> priceColumn;
	private ArrayList<Products> arrayListProduct;
	private StackPane root;
	// POP UP
	private VBox addToCartPopUp = new VBox();
	GridPane gp = new GridPane();
	private Button addToCartBtn;
	private Label pageTitle;

	public HomeUserView() {
		menuTopUser();
		initialization1();
		setLayout1();
		setComponentStyle1();
	}

	private void initialization1() {
		addToCartBtn = new Button("Add to Cart");
		pageTitle = new Label();
		listProduct = new TableView<>();
		idColumn = new TableColumn<>("Id");
		nameColumn = new TableColumn<>("Name");
		genreColumn = new TableColumn<>("Genre");
		stockColumn = new TableColumn<>("Stock");
		priceColumn = new TableColumn<>("Price");
		arrayListProduct = new ArrayList<>();
		addToCartPopUp = new VBox();
		root = new StackPane();

		idColumn.setCellValueFactory(new PropertyValueFactory<>("productID"));
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
		genreColumn.setCellValueFactory(new PropertyValueFactory<>("genre"));
		stockColumn.setCellValueFactory(new PropertyValueFactory<>("stock"));
		priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));

		listProduct.getColumns().addAll(idColumn, nameColumn, genreColumn, stockColumn, priceColumn);
		listProduct.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

	}

	private void setComponentStyle1() {
		pageTitle.setFont(Font.font(null, FontWeight.BOLD, 50));
		listProduct.setPrefSize(1200, 600);
		addToCartBtn.setPrefSize(150, 100);
		addToCartBtn.setStyle("-fx-background-color:gray; -fx-text-fill:white;");
	}

	private void setLayout1() {
		gp.add(pageTitle, 0, 0);
		gp.add(listProduct, 0, 1);
		gp.add(addToCartBtn, 0, 2);
		gp.setAlignment(Pos.TOP_LEFT);
		gp.setHalignment(addToCartBtn, HPos.CENTER);
		bp.setCenter(gp);
		root.getChildren().add(bp);
	}
	
	

	public StackPane getRoot() {
		return root;
	}

	public VBox getAddToCartPopUp() {
		return addToCartPopUp;
	}

	public ArrayList<Products> getArrayListProduct() {
		return arrayListProduct;
	}

	public TableView<Products> getListProduct() {
		return listProduct;
	}

	public Button getAddToCartBtn() {
		return addToCartBtn;
	}

	public Label getPageTitle() {
		return pageTitle;
	}

	public Scene homeUserScene() {
		return new Scene(root, 1200, 700);
	}

}
