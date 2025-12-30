package bpi.project.library;

public class User {
	
	private String name;
	private int id;
	private int borrowCount; //A user can borrow up to 5 Books
	
	
	public User(int id, String name) {
		this.id = id;
		this.name = name;
		borrowCount = 0;
	}
	

	//getters
	public String getName() {
		return name;
	}

	public int getId() {
		return id;
	}
	
	public int getBorrowCount() {
		return borrowCount;
	}
	
	//setters
	public void setId(int id) {
		this.id = id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setBorrowedCount(int borrowCount) {
		this.borrowCount = borrowCount;
	}
	
	//methods: A user can borrow or return a book
	
	public void borrowBook() {
		borrowCount++;
	}
	
	public void returnBook() {
		borrowCount--;
	}
	
	
	
	
}
