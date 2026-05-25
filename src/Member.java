// Sachin_Singh_Bade   	Student_No: 5117566		BIT504_Assignment2

public class Member {

	private String memberID;
	private String firstName;
	private String lastName;
	private int age;
	Book book;

	// constructor
	public Member(String memberID, String firstName, String lastName, int age) {
		this.memberID = memberID;
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
	}

	@Override
	public String toString() {
		return memberID + " " + firstName + " " + lastName + " " + age;
	}

	// getter and setter methods
	public String getMemberID() {
		return memberID;
	}

	public void setMemberID(String memberID) {
		this.memberID = memberID;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

}
