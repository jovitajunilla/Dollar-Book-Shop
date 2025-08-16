package main.model;

public class Products {
	private String productID;
	private String name;
	private String genre;
	private int stock;
	private int price;
	
	public Products(String productID, String name, String genre, int stock, int price) {
		super();
		this.productID = productID;
		this.name = name;
		this.genre = genre;
		this.stock = stock;
		this.price = price;
	}

	public String getProductID() {
		return productID;
	}

	public void setProductID(String productID) {
		this.productID = productID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	

}
