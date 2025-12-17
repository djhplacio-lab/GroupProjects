package bpi.module3.project1;

public class Product {
	private String name;
	private double price;
	
	public Product(String name, double price) {
		this.name = name;
		this.price = price;
	}
	
	//getters
	public String getName() {
		return name;
	}
	
	public double getPrice() {
		return price;
	}
	
	//setters
	public void setName(String name) {
		this.name = name;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
		
}
