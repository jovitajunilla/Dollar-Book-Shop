package main.model;

public class Carts {
	private String ProductID;
	private String Name;
	private String Genre;
	private Integer Price;
	private Integer Quantity;
	private Integer Total;

	public Carts(String productID, String name, String genre, Integer price, Integer quantity, Integer total) {
		super();
		ProductID = productID;
		Name = name;
		Genre = genre;
		Price = price;
		Quantity = quantity;
		Total = total;
	}

	public String getProductID() {
		return ProductID;
	}

	public void setProductID(String productID) {
		ProductID = productID;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public String getGenre() {
		return Genre;
	}

	public void setGenre(String genre) {
		Genre = genre;
	}

	public Integer getPrice() {
		return Price;
	}

	public void setPrice(Integer price) {
		Price = price;
	}

	public Integer getQuantity() {
		return Quantity;
	}

	public void setQuantity(Integer quantity) {
		Quantity = quantity;
	}

	public Integer getTotal() {
		return Total;
	}

	public void setTotal(Integer total) {
		Total = total;
	}

}
