package bpi.project.library;



public class Loan {


	private User user;
	private Book book;
	
	public Loan(User user, Book book) {
		this.user = user;
		this.book = book;
	}
	
	//getters

	public User getUser() {
		return user;
	}
	
	public Book getBook() {
		return book;
	}

	//setters
	
	public void setUser(User user) {
		this.user = user;
	}
	
	public void setBook(Book book) {
		this.book = book;
	}
	
}
