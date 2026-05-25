// Sachin_Singh_Bade   	Student_No: 5117566		BIT504_Assignment2

import java.util.Scanner;

public class BookManagementMenu {
	public static void bookManagementMenu(Scanner scanner, LibrarySystem system) {
		String input;

		do {
			System.out.println("\n\n*** Book Management Menu ***\n");
			System.out.println("a. Display all books");
			System.out.println("b. Display borrowed books");
			System.out.println("c. Display unborrowed books");
			System.out.println("d. Add a new book");
			System.out.println("e. Return");
			input = scanner.nextLine();

			// Displaying all books
			if (input.equalsIgnoreCase("a")) {
				System.out.println("\n\n***Book Catalogue***");
				// printing menu/header
				System.out.printf("%-8s %-20s %-25s %-15s %-12s %-20s %-5s%n", "BookID", "ISBN", "Title", "Author",
						"Date", "Genre", "Age");

				// printing book details and aligning with the menu
				for (Book b : system.getBooks()) {
					System.out.printf("%-8s %-20s %-25s %-15s %-12s %-20s %-5d%n", b.getBookID(), b.getISBN(),
							b.getTitleOfTheBook(), b.getAuthor(), b.getDateOfPublication(), b.getGenre(),
							b.getAgeRating());
				}
			}

			// Display borrowed books
			else if (input.equalsIgnoreCase("b")) {
				System.out.println("\n*** Books Unavailable for loan ***");
				System.out.println();
				// printing the header
				System.out.printf("%-8s %-20s %-25s %-15s %-12s %-20s %-5s%n", "BookID", "ISBN", "Title", "Author",
						"Date", "Genre", "Age");

				for (Book b : system.getBooks()) {
					if (b.isBorrowed()) { // print books that are unavailable
						System.out.printf("%-8s %-20s %-25s %-15s %-12s %-20s %-5d%n", b.getBookID(), b.getISBN(),
								b.getTitleOfTheBook(), b.getAuthor(), b.getDateOfPublication(), b.getGenre(),
								b.getAgeRating());
					}
				}
			}

			// Display un-borrowed books
			else if (input.equalsIgnoreCase("c")) {
				System.out.println("\n*** Books available for loan ***\n");
				// printing header
				System.out.printf("%-8s %-20s %-25s %-15s %-12s %-20s %-5s%n", "BookID", "ISBN", "Title", "Author",
						"Date", "Genre", "Age");

				for (Book b : system.getBooks()) {
					if (!b.isBorrowed()) { // print all the books that are available for loan
						System.out.printf("%-8s %-20s %-25s %-15s %-12s %-20s %-5d%n", b.getBookID(), b.getISBN(),
								b.getTitleOfTheBook(), b.getAuthor(), b.getDateOfPublication(), b.getGenre(),
								b.getAgeRating());
					}
				}
			}

			// Adding new book
			else if (input.equalsIgnoreCase("d")) {
				System.out.println("\n*** Add a new book ***\n");

				String ISBN;
				String titleOfTheBook;
				String author;
				String dateOfPublication;
				String genre;
				int ageRating;
				boolean check;
				// Request book's unique ISBN
				do {
					System.out.println("Please enter the 10 characters long ISBN:");
					ISBN = scanner.nextLine().trim();
					check = false;
					if (ISBN.length() < 10) {
						System.out.println("Invalid input. ISBN must be 10 characters long. Please try again!");
					} else {
						for (Book b : system.getBooks()) { // check if the ISBN exists in the library
							if (b.getISBN().contains(ISBN)) {
								check = true;
								break; // break the loop if its true
							}
						}
						if (check) { // show an error if the the check value is true
							System.out.println("Error. This ISBN exists in the library.");
						}
					}
				} while (ISBN.length() < 10 || check); // loop if the entered ISBN number is less than 10

				ISBN = "978-" + ISBN + "-" + 1; // add "978-" in front of the ISBN to match the book code

				// Request book's title
				do {
					System.out.println("Please enter the title of the book:");
					titleOfTheBook = scanner.nextLine().trim();
					if (titleOfTheBook.isEmpty()) { // if blank/empty show an error
						System.out.println("Required field, cannot leave this empty.");
					}
				} while (titleOfTheBook.isEmpty()); // loop if the field is empty

				// Request author's name
				do {
					System.out.println("Please enter author's name:");
					author = scanner.nextLine().trim();
					if (author.isEmpty()) { // if blank/empty show an error
						System.out.println("Required field. Cannot leave this empty.");
					}
				} while (author.isEmpty()); // loop if the field is empty

				// Request book's date of publication
				do {
					System.out.println("Please enter the date of publication (Date/Month/Day):");
					dateOfPublication = scanner.nextLine().trim();
					if (dateOfPublication.isEmpty()) { // if blank/empty show an error
						System.out.println("Required field.Cannot leave this empty.");
					}
				} while (dateOfPublication.isEmpty()); // loop if the field is empty

				// Request book's genre
				do {
					System.out.println("Please enter genre of the book");
					genre = scanner.nextLine().trim();
					if (genre.isEmpty()) { // if blank/empty show an error
						System.out.println("Required field. Cannot leave this empty");
					}
				} while (genre.isEmpty()); // loop if the field is empty

				// Request book's age rating
				do {
					System.out.println("Please enter the age rating between 0 and 125");
					String age = scanner.nextLine().trim();

					if (!age.matches("\\d+")) { // check of any digits are entered if not show an error
						System.out.println("Invalid input. Please enter only numbers.");
						ageRating = -1; // to enter the loop
					} else {
						ageRating = Integer.parseInt(age); // convert it into an integer
						if (ageRating < 0 || ageRating > 125) {
							System.out.println("Error: Age must be between 0 and 125.");
						}
					}

				} while (ageRating < 0 || ageRating > 125); // loop until required

				String id = "" + (system.getBooks().size() + 1); // Create a unique id for each book added

				// Save a new book to the Books.txt file
				Book newBook = new Book(id, ISBN, titleOfTheBook, author, dateOfPublication, genre, ageRating);
				system.addBook(newBook);
			}

			else if (input.equalsIgnoreCase("e")) { // return to main menu
				System.out.println("Returning to the main menu...\n\n");
			}

			else { // show an error if the entered value is invalid
				System.out.println("Invalid input! Please try again.");
			}
		} while (!input.equalsIgnoreCase("e"));

	}
}
