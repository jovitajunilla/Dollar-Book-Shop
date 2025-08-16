package main.view;

import java.util.ArrayList;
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
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import main.model.Carts;
import main.model.MenuTop;

public class CartView extends MenuTop {
	GridPane gp = new GridPane();
	FlowPane fp = new FlowPane();
	private Label pageTitle;
	private TableView<Carts> listCart;
	private TableColumn<Carts, String> idColumn;
	private TableColumn<Carts, String> nameColumn;
	private TableColumn<Carts, String> genreColumn;
	private TableColumn<Carts, Integer> priceColumn;
	private TableColumn<Carts, Integer> quantityColumn;
	private TableColumn<Carts, Integer> totalColumn;
	private ArrayList<Carts> arrayListCart;
	private Spinner<Integer> quantity;
	private Button removeBtn, checkoutBtn, updateBtn;

	public CartView() {
		menuTopUser();
		initialization1();
		setLayout1();
		setComponentStyle1();
	}

	private void initialization1() {
		pageTitle = new Label();
		removeBtn = new Button("Remove");
		checkoutBtn = new Button("Checkout");
		updateBtn = new Button("Update");
		listCart = new TableView<>();
		
		idColumn = new TableColumn<>("Id");
		nameColumn = new TableColumn<>("Name");
		genreColumn = new TableColumn<>("Genre");
		priceColumn = new TableColumn<>("Price");
		quantityColumn = new TableColumn<>("Quantity");
		totalColumn = new TableColumn<>("Total");
		arrayListCart = new ArrayList<>();
		quantity = new Spinner<>(0,0,1);
		
		idColumn.setCellValueFactory(new PropertyValueFactory<>("ProductID"));
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("Name"));
		genreColumn.setCellValueFactory(new PropertyValueFactory<>("Genre"));
		priceColumn.setCellValueFactory(new PropertyValueFactory<>("Price"));
		quantityColumn.setCellValueFactory(new PropertyValueFactory<>("Quantity"));
		totalColumn.setCellValueFactory(new PropertyValueFactory<>("Total"));

		listCart.getColumns().addAll(idColumn, nameColumn, genreColumn, priceColumn, quantityColumn, totalColumn);
		listCart.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
	}

	private void setComponentStyle1() {
		pageTitle.setFont(Font.font(null, FontWeight.BOLD, 50));
		listCart.setPrefSize(1200, 600);

	}

	private void setLayout1() {
		fp.getChildren().addAll(removeBtn, checkoutBtn, updateBtn);
		gp.add(pageTitle, 0, 0);
		gp.add(listCart, 0, 1);
		gp.add(quantity, 0, 2);
		gp.add(fp, 0, 3);
		gp.setAlignment(Pos.TOP_LEFT);
		bp.setCenter(gp);

	}

	public Spinner<Integer> getQuantity() {
		return quantity;
	}

	public Button getRemoveBtn() {
		return removeBtn;
	}

	public Button getCheckoutBtn() {
		return checkoutBtn;
	}

	public Button getUpdateBtn() {
		return updateBtn;
	}

	public TableView<Carts> getListCart() {
		return listCart;
	}

	public ArrayList<Carts> getArrayListCart() {
		return arrayListCart;
	}

	public Label getPageTitle() {
		return pageTitle;
	}

	public Scene cartScene() {
		return new Scene(bp, 1200, 700);
	}
}
