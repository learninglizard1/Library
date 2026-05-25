// Sachin_Singh_Bade   	Student_No: 5117566		BIT504_Assignment2

public class Book {

	private String bookID;
	private String ISBN;
	private String titleOfTheBook;
	private String author;
	private String dateOfPublication;
	private String genre;
	private int ageRating;
	private boolean isBorrowed = false;
	Member member;
	private String borrowedByMemberID;

	// constructor
	public Book(String bookID, String ISBN, String titleOfTheBook, String author, String dateOfPublication,String genre, int ageRating) {
		this.bookID = bookID;
		this.ISBN = ISBN;
		this.titleOfTheBook = titleOfTheBook;
		this.author = author;
		this.dateOfPublication = dateOfPublication;
		this.genre = genre;
		this.ageRating = ageRating;
	}

	@Override
	public String toString() {
		return bookID + " " + ISBN + " " + titleOfTheBook + " " + author + " " + dateOfPublication + " " + genre + " " + ageRating;
	}

	
	// getter and setter methods
	public String getBookID() {
		return bookID;
	}

	public void setBookID(String bookID) {
		this.bookID = bookID;
	}

	public String getISBN() {
		return ISBN;
	}

	public void setISBN(String ISBN) {
		this.ISBN = ISBN;
	}

	public String getTitleOfTheBook() {
		return titleOfTheBook;
	}

	public void setTitleOfTheBook(String titleOfTheBook) {
		this.titleOfTheBook = titleOfTheBook;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getDateOfPublication() {
		return dateOfPublication;
	}

	public void setDateOfPublication(String dateOfPublication) {
		this.dateOfPublication = dateOfPublication;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public int getAgeRating() {
		return ageRating;
	}

	public void setAgeRating(int ageRating) {
		this.ageRating = ageRating;
	}
	
	public boolean isBorrowed() {
		return isBorrowed;
	}
	
	public void setBorrowed(boolean borrowed) {
		this.isBorrowed = borrowed;
	}
	
	public Member getMember() {
		return member;
	}
	
	public void setMember(Member member) {
		this.member = member;
	}
	
	public String getBorrowedByMemberID() {
		return borrowedByMemberID;
	}
	
	public void setBorrowedByMemberID(String borrowedByMemberID) {
		this.borrowedByMemberID = borrowedByMemberID;
	}
}
