// Sachin_Singh_Bade   	Student_No: 5117566		BIT504_Assignment2

import java.util.Scanner;

public class SearchMenu {

	public static void searchMenu(Scanner scanner, LibrarySystem system) {
		String input;

		do {
			System.out.println("\n\n*** Search Menu ***\n");
			System.out.println("a. Find a member");
			System.out.println("b. Find a book");
			System.out.println("c. Return");

			input = scanner.nextLine();

			boolean match = false;
			String searchName;
			String searchBook;

			// Member search
			if (input.equalsIgnoreCase("a")) {
				System.out.println("\n*** Search for a member ***\n");

				while (!match) { // loop until a match is found
					System.out.println("Please enter member's last name:");
					searchName = scanner.nextLine().trim().toLowerCase(); // trim and lower case the entered value

					for (Member m : system.getMembers()) {
						if (m.getLastName().toLowerCase().contains(searchName)) { // find partial match
							match = true;
							System.out.println("ID: " + m.getMemberID());
							System.out.println("Name: " + m.getFirstName() + " " + m.getLastName());
							System.out.println("Age: " + m.getAge());
							if (m.getBook() != null) {
								System.out.println("Borrowed book: " + m.getBook().getTitleOfTheBook());
							} else {
								System.out.println("Borrowed book: None");
							}
						}
					}
					if (!match) { // Displaying error when no members are found
						System.out.println("No member found. Please try again or type 'exit' to exit");
						System.out.println();
					}
					if (searchName.equalsIgnoreCase("exit")) { // to break the while loop
						System.out.println("Returning back to search menu...");
						break;
					}
				}

			} else if (input.equalsIgnoreCase("b")) {
				System.out.println("\n*** Search for a book ***\n");

				while (!match) { // loop until a match is found
					System.out.println("Please enter title's book");
					searchBook = scanner.nextLine().trim().toLowerCase(); // trim and lower case the entered value

					for (Book b : system.getBooks()) {
						if (b.getTitleOfTheBook().toLowerCase().contains(searchBook)) { // search the book with partial
																						// matches
							match = true;
							System.out.println("ID: " + b.getBookID());
							System.out.println("ISBN: " + b.getISBN());
							System.out.println("Title: " + b.getTitleOfTheBook());
							System.out.println("Author: " + b.getAuthor());
							System.out.println("Publish date: " + b.getDateOfPublication());
							System.out.println("Genre: " + b.getGenre());
							System.out.println("Age rating: " + b.getAgeRating());
							if (b.getMember() != null) { // if a member is found borrowing a book return their full name
								System.out.println("Borrowed by: " + b.getMember().getFirstName() + " "
										+ b.getMember().getLastName());
							} else {
								System.out.println("Borrowed by: None"); // if no one has borrowed any book return None
							}
						}
					}

					if (!match) { // Displaying error when no books are found
						System.out.println("No books were found. Please try again or type 'exit' to exit\n");
					}

					if (searchBook.equalsIgnoreCase("exit")) { // to break the while loop
						System.out.println("Returning back to search menu...");
						break;
					}

				}
			} else if (input.equalsIgnoreCase("c")) { // return to main menu
				System.out.println("Returning to the main menu.....");
			} else { // show an error if the entered value is invalid
				System.out.println("Invalid input! Please try again.");
			}
		} while (!input.equalsIgnoreCase("c"));
	}

}
