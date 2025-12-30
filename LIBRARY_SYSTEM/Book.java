package bpi.project.library;



public class Book {
	
	// adding this "id" to give you an idea on what options you can do
	private Integer id;
	private String title;
	private String author;
	private boolean isBorrowed;
	// feel free to add fields that may help
	
	public Book(Integer id, String title, String author) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.isBorrowed = false;
		
	}
	//getters
	public Integer getId() {
		return id;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public boolean getIsBorrowed() {
		return isBorrowed;
	}
	
	//setters
	public void setId(Integer id) {
		this.id = id;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setAuthor(String author) {
		this.author = author;
	}
	
	public void setIsBorrowed(boolean isBorrowed) {
		this.isBorrowed = isBorrowed;
	}
}
