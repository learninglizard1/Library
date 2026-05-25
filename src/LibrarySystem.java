// Sachin_Singh_Bade   	Student_No: 5117566		BIT504_Assignment2

import java.util.ArrayList;

public class LibrarySystem {
	private static LibrarySystem instance;
	private ArrayList<Member> members;
	private ArrayList<Book> books;

	private LibrarySystem() {
		File_Reader reader = new File_Reader();
		members = reader.readMembers("Members.txt");
		books = reader.readBooks("Books.txt");
		relinkData();
	}

	public static LibrarySystem getInstance() {
		if (instance == null) {
			instance = new LibrarySystem();
		}
		return instance;
	}

	public ArrayList<Member> getMembers() {
		return members;
	}

	public ArrayList<Book> getBooks() {
		return books;
	}

	public void addMember(Member m) {
		members.add(m);
		saveMembers();
	}

	public void addBook(Book b) {
		books.add(b);
		saveBooks();
	}

	public void saveMembers() {
		WriteFile write = new WriteFile();
		write.saveMembers("data/Members.txt", members);
	}

	public void saveBooks() {
		WriteFile write = new WriteFile();
		write.saveBooks("data/Books.txt", books);
	}

	public void relinkData() {
		for (Book b : books) {
			String bID = b.getBorrowedByMemberID();
			
			if (bID != null && !bID.equalsIgnoreCase("None")) {
				for (Member m: members) {
					if(m.getMemberID().equals(bID)) {
						b.setMember(m);
						m.setBook(b);
						break;
					}
				}
			}
		}
	}
}