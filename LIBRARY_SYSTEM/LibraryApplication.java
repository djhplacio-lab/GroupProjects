package bpi.project.library;

import java.util.Scanner;

/*
 * 1. Upon application start, ask user to create one User
 * 2. Create one Library object
 * 3. Initialize 5 Book objects and add it to all Library slots
 * 4. Display options:
 * 
 * - [1] Display All Books
 * - [2] Display Available Books
 * - [3] Display All Borrowed Books
 * - [4] Borrow Book
 * - [5] Return Book
 * - [6] Exit
 * 
 * - user selects the number of the option
 * ===============================================
 * 
 *	 [1] Display All Books
 * - Display all Books (ID, Title and Author) regardless if there is a Loan existing for that Book.
 *   
 *   [2] Display Available Books
 * - Display Books that do not have a Loan slot
 * 
 *   [3] Display All Borrowed Books 
 * - Display Books that have a Loan equivalent.
 * - Display the Book title and the User name of borrower
 *   
 *	 [4] Borrow Book
 * - Displays all available books and User selects what book to borrow
 * - Create a Loan object, set Loan id set Book and set User to current user
 * 
 * 	 [5] Return Book
 * - Display all Loans, user selects the Loan and removes that from the slot
 * 
 *   [6] Exit
 * - Stops the program  
 * */

public class LibraryApplication {
	
	private User user;
	private Library library;
	private static Scanner scanner = new Scanner(System.in);
	private static int option;
	private static int bookId;
	private String message;
	
	// Main Application Logic, call this in your Main.java
	public void start() {
		// initial user creation
		System.out.println("Ënter your name:");
		this.user = new User(1001, scanner.nextLine());

		// initial library creation
		this.library = new Library();
		//add books to the library
		library.addBook(new Book(1, "To Kill a Mockingbird","Harper Lee" ));
		library.addBook(new Book(2, "The Catcher in the Rye","J.D. Salinger" ));
		library.addBook(new Book(3, "The Great Gatsby","F. Scott Fitzgerald" ));
		library.addBook(new Book(4, "Moby Dick","Herman Melville" ));
		library.addBook(new Book(5, "Don Quixote","Miguel de Cervantes" ));
	
		do {
			displayMenu();
			
			//get and validate user input
			boolean isValid = true;
			while (true) {
				System.out.println("Enter choice:");
				if (scanner.hasNextInt()) {
					option = scanner.nextInt();
					scanner.nextLine();
					break;
				} else {
					isValid = false;
					System.out.println("Invalid input. Please enter a number.");
					scanner.nextLine();
				}
			}
			
			switch(option) {
			case 1: //Display all books
				library.displayAllBooks();
				break;
			case 2: //Display all available books
				library.displayAvailableBoks();
				break;
			case 3: //Display all borrowed books
				library.displayBorrowedBooks(user);
				break;
			case 4: //Borrow Book
				System.out.println("Enter the Id of the book you want to borrow:");
				bookId = scanner.nextInt();
				message = library.borrowBook(user, bookId);
				System.out.println(message);
				break;
			case 5: //Return Book
				library.displayBorrowedBooks(user);
				if ( user.getBorrowCount()!= 0) {
					System.out.println("Enter the Id of the book you want to retun:");
					bookId = scanner.nextInt();
					message = library.returnBook(user, bookId);
					System.out.println(message);
				}
				break;
			case 6: //Exit
				System.out.println("Program ends...");
				break;
			default:
				System.out.println("Invalid option! Try again!");
				break;
			}
				
		} while(option != 6);
		scanner.close();
	
	}
		public void displayMenu() {
			System.out.println("------- WELCOME, " + user.getName() + "! -------");
			System.out.println("[1] Display All Books");
			System.out.println("[2] Display Available Books");
			System.out.println("[3] Display All Borrowed Boks");
			System.out.println("[4] Borrow Book");
			System.out.println("[5] Return Book");
			System.out.println("[6] Exit");
		}
	}
	
	

