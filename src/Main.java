// Sachin_Singh_Bade   	Student_No: 5117566		BIT504_Assignment2

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		LibrarySystem system = LibrarySystem.getInstance();

		// Loads and prints all the members from the Members.txt file
		for (Member m : system.getMembers()) {
			System.out.println(m + "\n");
		}

		// Loads and prints all the books from the Books.txt file
		for (Book b : system.getBooks()) {
			System.out.println(b);
		}

		Scanner scanner = new Scanner(System.in);
		String option;
		do {
			// Main menu
			System.out.println("\n*** Main Menu ***\n");
			System.out.println("1. Book Management");
			System.out.println("2. Member Management");
			System.out.println("3. Loan Management");
			System.out.println("4. Search");
			System.out.println("5. Exit");
			option = scanner.nextLine().trim();

			switch (option) {
			case "1":
				BookManagementMenu.bookManagementMenu(scanner, system);
				break;
			case "2":
				MemberMenu.memberMenu(scanner, system);
				break;
			case "3":
				LoanManagementMenu.loanManagementMenu(scanner, system);
				break;
			case "4":
				SearchMenu.searchMenu(scanner, system);
				break;
			case "5":
				System.out.println("Thank you! Exiting...");
				break;
			default:
				System.out.println("Invalid input! Please enter a number between 1 and 5.");
				break;
			}

		} while (!option.equals("5"));

		scanner.close();
	}
}
