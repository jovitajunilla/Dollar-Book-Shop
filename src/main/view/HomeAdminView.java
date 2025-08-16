package main.view;

import java.util.ArrayList;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import main.model.MenuTop;
import main.model.Products;

public class HomeAdminView extends MenuTop{
	private Label pageTitle;
	FlowPane fp = new FlowPane();
	GridPane gp = new GridPane();
	GridPane gp2 = new GridPane();
	private TableView<Products> listProduct;
	private TableColumn<Products, String> idColumn;
	private TableColumn<Products, String> nameColumn;
	private TableColumn<Products, String> genreColumn;
	private TableColumn<Products, Integer> stockColumn;
	private TableColumn<Products, Integer> priceColumn;
	private ArrayList<Products> arrayListProduct;
	private Label name, genre, stock, price;
	private TextField nameTF, genreTF, priceTF;
	private Spinner<Integer> stockSP;
	private Button deleteBtn, addBtn, updateBtn;
	
	public HomeAdminView() {
		menuTopAdmin();
		initialization1();
		setLayout1();
		setComponentStyle1();
	}
	
	private void initialization1() {
		pageTitle = new Label();listProduct = new TableView<>();
		idColumn = new TableColumn<>("Id");
		nameColumn = new TableColumn<>("Name");
		genreColumn = new TableColumn<>("Genre");
		stockColumn = new TableColumn<>("Stock");
		priceColumn = new TableColumn<>("Price");
		arrayListProduct = new ArrayList<>();
		
		name = new Label("Name");
		genre = new Label("Genre");
		stock = new Label("Stock");
		price = new Label("Price");
		nameTF = new TextField();
		genreTF = new TextField();
		stockSP = new Spinner<Integer>(0,1000,0,1);
		priceTF = new TextField();
		deleteBtn = new Button("Delete");
		addBtn = new Button("Add");
		updateBtn = new Button("Update");
		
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
		listProduct.setPrefSize(1200, 400);
		nameTF.setPromptText("Name");
		genreTF.setPromptText("Genre");
		priceTF.setPromptText("Price");
		deleteBtn.setPrefWidth(100);
		addBtn.setPrefWidth(100);
		updateBtn.setPrefWidth(100);

	}

	private void setLayout1() {
		gp.add(pageTitle, 0, 0);
		gp.add(listProduct, 0, 1);
		gp.setAlignment(Pos.TOP_LEFT);
		bp.setCenter(gp);
		
		fp.getChildren().addAll(deleteBtn, addBtn, updateBtn);
		fp.setHgap(20);
		gp2.add(name, 0, 0);
		gp2.add(nameTF, 0, 1);
		gp2.add(genre, 0, 2);
		gp2.add(genreTF, 0, 3);
		gp2.add(stock, 0, 4);
		gp2.add(stockSP, 0, 5);
		gp2.add(price, 0, 6);
		gp2.add(priceTF, 0, 7);
		gp2.add(fp, 0, 8);
		gp2.setMaxWidth(340);
		bp.setBottom(gp2);
		bp.setAlignment(gp2, Pos.CENTER);
		gp2.setMargin(fp, new Insets(0,0,5,0));
	}
	
	
	

	public TextField getNameTF() {
		return nameTF;
	}

	public TextField getGenreTF() {
		return genreTF;
	}

	public TextField getPriceTF() {
		return priceTF;
	}

	public Spinner<Integer> getStockSP() {
		return stockSP;
	}

	public Button getDeleteBtn() {
		return deleteBtn;
	}

	public Button getAddBtn() {
		return addBtn;
	}

	public Button getUpdateBtn() {
		return updateBtn;
	}

	public ArrayList<Products> getArrayListProduct() {
		return arrayListProduct;
	}

	public TableView<Products> getListProduct() {
		return listProduct;
	}

	public Label getPageTitle() {
		return pageTitle;
	}

	public Scene homeAdminScene() {
		return new Scene(bp, 1200, 700);
	}

}
