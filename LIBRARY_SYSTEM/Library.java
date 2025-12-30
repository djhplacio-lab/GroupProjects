package bpi.project.library;



public class Library {
   // can contain up to 5 books	
	private Book[] books = new Book[5];
	private Loan[] loans = new Loan[5]; 
	private int bookCount = 0;
	
	//add a book to the library
	public void addBook(Book book) {
		if (bookCount <5) {
			books[bookCount] = book;
			bookCount++;
		}
	}
	
	//display all books
	public void displayAllBooks() {
		System.out.println("===== DISPLAYING ALL BOOKS =====");
		
		for (int i = 0; i < books.length; i++) {
			System.out.println("Book Id: " + books[i].getId());
			System.out.println("Title: " + books[i].getTitle());
			System.out.println("Author: " + books[i].getAuthor());
			System.out.println("--------------------------------");
		}
	}
	
	//display all available books
	public void displayAvailableBoks() {
		System.out.println("===== DISPLAYING AVAILABLE BOOKS =====");
		for (int i = 0; i < books.length; i++) {
			Book book = books[i];
			if (book.getIsBorrowed() == false) {
				System.out.println("Book Id: " + books[i].getId());
				System.out.println("Title: " + books[i].getTitle());
				System.out.println("Author: " + books[i].getAuthor());
				System.out.println("--------------------------------");
			}		
		}	
		System.out.println("================ E N D ==============");
	}
	
	//display all borrowed books
	public void displayBorrowedBooks(User user) {
		System.out.println("===== DISPLAYING BORROWED BOOKS =====");
		for (int i = 0; i < loans.length; i++) {
			if (loans[i] != null) {
				System.out.println("Book ID: " + loans[i].getBook().getId());
				System.out.println("Title: " + loans[i].getBook().getTitle());
				System.out.println("Borrower: " + loans[i].getUser().getName());
				System.out.println("--------------------------------");
				//loanCount++;
				
			} 
		}	
		
		if (user.getBorrowCount() == 0) {
			System.out.println("NO ACTIVE LOAN");
		}
		System.out.println("================ E N D ==============");
	}
		
	//Borrow a book
	public String borrowBook(User user, int bookId) {		
		//get the book to be borrowed using book id
		Book bookToBorrow = findBookById(bookId);
		
		//validate the number of borrowed books
		if (user.getBorrowCount() == 5) {
			return "Maximum number of books the can be borrowed has been reached";
		}
		
		//validate if book is existing
		if (bookToBorrow == null){
			return "Book not found";
		}
		
		//validate if book is available
		if (bookToBorrow.getIsBorrowed() == true) {
			return "Book is not available";
		}
		
		//create a loan
		int loanIndex = getEmptyLoanSlot();
		if (loanIndex != -1) {
			loans[loanIndex] = new Loan(user, bookToBorrow);
			bookToBorrow.setIsBorrowed(true);
			user.borrowBook();
			return "Success! You have borrowed " + bookToBorrow.getTitle();
		} else {
			return ("Loan slot is full");
		}
		
	}
	
	//Return a book
	public String returnBook(User user, int bookId) {
		//get the book to be borrowed using book id
		Book bookToReturn = findBookById(bookId);
		
		//validate if book is existing
		if (bookToReturn == null){
			return "Book not found";
		}
		
		for (int i = 0; i < loans.length; i++ ) {
			if (loans[i] != null) {
				if (loans[i].getBook().getId() == bookId) {
					loans[i] = null;
					user.returnBook();
					bookToReturn.setIsBorrowed(false);
					return "Success! Book has been returned.";
				}
			
			} 
			
		}
		
		return "Book not found in Loans";
	}
	
	//get the book object by book id
	public Book findBookById(int bookID) {
		for  (int i = 0; i < books.length; i++) {
			 Book book = books[i];
			 if (book.getId() == bookID) {
				 return book;
			 } 
		 }
		return null;
	}
		
	//check if there is an available loan slot
	public int getEmptyLoanSlot() {
		for (int i = 0; i < loans.length; i++ ) {
			if (loans[i] == null) {
				return i;
			
			} 
		}
		return -1;
	}

}
