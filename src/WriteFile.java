// Sachin_Singh_Bade   	Student_No: 5117566		BIT504_Assignment2

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class WriteFile {
	
	public void saveMembers(String fileName, ArrayList<Member> members) {
		
		try(FileWriter writer = new FileWriter(fileName)) {
			// save member details in the Members.txt file
			for (Member m: members) {
				// Get book ID if it exists, otherwise "None"
				String bookID = (m.getBook() != null) ? m.getBook().getBookID() : "None" ;
				writer.write(
				m.getMemberID() + "," +
				m.getFirstName() + "," +
				m.getLastName() + "," +
				m.getAge() + "," +
				bookID + "\n"
				);
 			}
		} catch(IOException e) { // catching error
			System.out.println("Error saving members.");
		}
	}
	
	
	public void saveBooks(String fileName, ArrayList<Book> books) {
		// save book details in the Books.txt file
		try(FileWriter writer = new FileWriter(fileName)) {
			
			for (Book b: books) {
				// Get Member ID if it exists, otherwise "None"
				String borrowerID = (b.getMember() != null) ? b.getMember().getMemberID(): "None";
				writer.write(
				b.getBookID() + "," +		
				b.getISBN() + "," +
				b.getTitleOfTheBook() + "," +
				b.getAuthor() + "," +
				b.getDateOfPublication() + "," +
				b.getGenre() + "," +
				b.getAgeRating() + "," +
				b.isBorrowed() + "," + 
				borrowerID + "\n"
				);
			}
			
		}catch (IOException e) { // catching error
			System.out.println("Error saving books");
		}
	}

}
