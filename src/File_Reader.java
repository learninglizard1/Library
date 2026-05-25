// Sachin_Singh_Bade   	Student_No: 5117566		BIT504_Assignment2

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class File_Reader {
	public ArrayList<Member> readMembers(String fileName) {
		ArrayList<Member> members = new ArrayList<>();
		
		// reading file members.txt
		try(Scanner reader = new Scanner (new File ("data/Members.txt"))) {
			while (reader.hasNextLine()) {
				String [] data = reader.nextLine().split(",");
				
				if (data.length < 4) continue;
				
				String memberID = data[0].trim();
				String firstName = data[1].trim();
				String lastName = data[2].trim();
				int age = Integer.parseInt(data[3].trim());
				
				members.add(new Member(memberID, firstName, lastName, age));
				
			} 
			
		} catch (FileNotFoundException e) {
			System.out.println("An error occurred while opening " + fileName);
			e.printStackTrace();
		}
		return members;	
	}
	
	public ArrayList<Book> readBooks(String fileName) {
		ArrayList<Book> books = new ArrayList<>();

		// reading file books.txt
		try (Scanner reader = new Scanner(new File ("data/Books.txt"))) {
			while(reader.hasNextLine()) {
				String[] data = reader.nextLine().split(",");
				
				if(data.length < 7) continue;
				
				String bookID = data[0].trim();
				String ISBN = data[1].trim();
				String titleOfTheBook = data[2].trim();
				String author = data[3].trim();
				String dateOfPublication = data[4].trim();
				String genre = data[5].trim();
				int ageRating = Integer.parseInt(data[6].trim());
				
				Book b = new Book(bookID, ISBN, titleOfTheBook, author, dateOfPublication, genre, ageRating);
				
				
				if (data.length >= 9) {
	                b.setBorrowed(Boolean.parseBoolean(data[7].trim()));
	                b.setBorrowedByMemberID(data[8].trim()); 
	            }
				
				books.add(b);
			}
		
		} catch (FileNotFoundException e) {
			System.out.println("An error occurred while opening file " + fileName);
			e.printStackTrace();
		}
		return books;	
	}
}
