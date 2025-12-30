package bpi.module3.project1;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class CashierCheckout {
	private static Queue<Product> productQueue = new LinkedList<>();
	private static double totalBill = 0.00;
	
	private static Scanner scanner = new Scanner(System.in);
	private static int option;
	
	public static void main(String[] args) {
		//initialize 5 products
		productQueue.add(new Product("Apple",10.00));
		productQueue.add(new Product("Banana",15.00));
		productQueue.add(new Product("Carrot",20.00));
		productQueue.add(new Product("Durian",50.00));
		productQueue.add(new Product("Eggplant",30.00));
		
		do {
			displayMenu();
			option = scanner.nextInt();
			scanner.nextLine();
			
			
			switch(option) {
			case 1: //Add a product
				addProduct();
				break;
			case 2: //Process next product
				processNextProduct();
				break;
			case 3: //Check number of products
				checkNumberOfProducts();
				break;
			case 4: //View total bill so far
				System.out.println("Current Total Bill: Php " + totalBill);
				break;
			case 5: //Exit
				System.out.println("Closing Cashier line...");
				System.out.println("Final Total Bill: Php " + totalBill);
				break;
			default:
				System.out.println("Invalid option! Try again!");
				break;
			
			}
			
		} while(option != 5);
		scanner.close();
		
	}
	
	private static void displayMenu() {
		System.out.println("---- CASHIER CHECKOUT MENU ----");
		System.out.println("1 - Add a product");
		System.out.println("2 - Process Next Product");
		System.out.println("3 - Check number of Products");
		System.out.println("4 - View total bill so far");
		System.out.println("5 - Exit");
		System.out.println("-------------------------------");
		System.out.println("Enter choice:");
	}
	
	private static void addProduct() {
		System.out.println("Enter product name:");
		String name = scanner.nextLine();
		double price;
		
		while (true) {
			System.out.println("Enter product price (Php:):");
			
			if (scanner.hasNextDouble()) {
				price = scanner.nextDouble();
				if (price >=0) {
					break;
				} else {
					System.out.println("Price must not be negative.");
				}
			} else {
				System.out.println("Invalid price. Please enter a number.");
			}
			scanner.nextLine();
			
		}
		productQueue.add(new Product(name,price));
		System.out.println("Product added to the queue");
		
	}
	
	private static void processNextProduct() {
		//handle empty queue
		if (productQueue.isEmpty()){
			System.out.println("The queue is empty!");
			return;
		}
		
		Product product = productQueue.remove();
		totalBill += product.getPrice();
		System.out.println("Processed: " + product.getName() + "(Php " + product.getPrice() + ")");
		System.out.println("Current Total Bill: Php " + totalBill);
		
	}
	
	private static void checkNumberOfProducts() {
		//handle empty queue
		if (productQueue.isEmpty()){
			System.out.println("The queue is empty!");
			return;
		}
		
		System.out.println("Number of products in queue: " + productQueue.size());
		for (Product product : productQueue) {
			System.out.println(product.getName() + "(Php " + product.getPrice() + ")");
		}
		
	}

}
