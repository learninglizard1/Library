// Sachin_Singh_Bade   	Student_No: 5117566		BIT504_Assignment2

import java.util.Scanner;

public class LoanManagementMenu {
	public static void loanManagementMenu(Scanner scanner, LibrarySystem system) {
		String input;
		do {
			System.out.println("\n\n***Loan Management Menu***\n");
			System.out.println("a. Check out a book");
			System.out.println("b. Check in a book");
			System.out.println("c. Return");

			input = scanner.nextLine();

			String bookID;
			String memberID;

			// Check-out a book
			if (input.equalsIgnoreCase("a")) {
				Book searchBook = null; // variable to store book search
				while (searchBook == null) {
					System.out.println("Please enter book ID");
					bookID = scanner.nextLine();

					if (bookID.equalsIgnoreCase("exit")) {
						System.out.println("Check-out cancelled");
						break;
					}

					for (Book b : system.getBooks()) {
						if (b.getBookID().equals(bookID)) {
							searchBook = b;
							break;
						}
					}

					if (searchBook == null) { // show an error if no books were found
						System.out.println("Book ID not found.");
					} else if (searchBook.isBorrowed()) { // If the book is checked out show an error
						System.out.println("This book has been checked out.");
						searchBook = null;
					} else { // if correct Book ID is entered
						if (searchBook != null) {
							Member searchMember = null; // variable to store member search
							while (searchMember == null) {
								System.out.println("Please enter your member ID");
								memberID = scanner.nextLine();

								for (Member m : system.getMembers()) {
									if (m.getMemberID().equals(memberID)) {
										searchMember = m;
										break;
									}
								}

								if (searchMember == null) { // error if no members were found
									System.out.println("No member found!");
								} else if (searchMember.getAge() < searchBook.getAgeRating()) { // age check
									System.out
											.println("Sorry, you do not meet the age requirement to borrow this book.");
								} else if (searchMember.getBook() != null) { // error if a member tries to loan 2 books
									System.out.println("Sorry, you can only borrow one book at a time.");
								} else {
									searchBook.setBorrowed(true); //
									searchBook.setMember(searchMember); // Linking a member to a book
									searchMember.setBook(searchBook); // Linking a book to a member	
									system.saveBooks();
									system.saveMembers();

									// Displaying a message after a member successfully checks out a book
									System.out.println();
									System.out.println("Thank you, " + searchMember.getFirstName() + " "
											+ searchMember.getLastName()
											+ ". You have succesfully checked out a book.\nBook Title: "
											+ searchBook.getTitleOfTheBook());
									System.out.println();
								}
							}
						}
					}

				}
			}
			// Check-in a book
			else if (input.equalsIgnoreCase("b")) {
				Book checkIn = null;

				while (checkIn == null) { // Run this until a borrowed book is found
					boolean found = false;
					System.out.println("Please enter the book ID:");
					bookID = scanner.nextLine();

					if (bookID.equalsIgnoreCase("exit")) { // To stop the loop and return to the main menu
						System.out.println("Check-in cancelled");
						break;
					}

					for (Book b : system.getBooks()) { // Go through the books list
						if (b.getBookID().equals(bookID)) {
							found = true;

							if (!b.isBorrowed()) { // if the entered book id is not borrowed
								System.out.println("Error: Unavailable for check in.");
								System.out.println("This book has not been checked out yet.\n");
							} else {
								checkIn = b;
							}
							break;
						}

					}

					if (!found) { // if the entered book ID is not in the list
						System.out.println("Error: No such book in the list.");
						System.out.println();

					} else if (checkIn != null) { // break out of while loop once a borrowed book is found
						break;
					}

				}

				if (checkIn != null) {
					Member m = checkIn.getMember(); // get the member who has the book

					if (m != null) {
						m.setBook(null); // member no longer holds a book
					}
					System.out.println("Thank you, " + m.getFirstName() + " " + m.getLastName() + "." + " Book '"
							+ checkIn.getTitleOfTheBook() + "' checked in succesfully. See you soon!");
					checkIn.setBorrowed(false); // set the book available for loan
					checkIn.setMember(null); // remove the member's information from the book
					system.saveBooks();
					system.saveMembers();
				}
			}

			else if (input.equalsIgnoreCase("c")) { // return to main menu
				System.out.println("Returning to the main menu...\n\n");
			} else { // show an error if the entered value is invalid
				System.out.println("Invalid input! Please try again.");
			}
		} while (!input.equalsIgnoreCase("c"));

	}
}
