// Sachin_Singh_Bade   	Student_No: 5117566		BIT504_Assignment2

import java.util.Scanner;

public class MemberMenu {

	public static void memberMenu(Scanner scanner, LibrarySystem system) {
		String input;
		
		do {
			System.out.println("\n\n*** Member Management Menu ***\n");
			System.out.println("a. Display all members");
			System.out.println("b. Add a new member");
			System.out.println("c. Return");
		
			input = scanner.nextLine();
			
			if (input.equalsIgnoreCase("a")) {  // Displaying all members
				System.out.println("\n*** Members ***");
				System.out.printf("%-10s %-12s %-12s %-5s%n",
			            "MemberID", "First Name", "Last Name", "Age");

			    for (Member m : system.getMembers()) {
			        System.out.printf("%-10s %-12s %-12s %-5d%n",
			                m.getMemberID(),
			                m.getFirstName(),
			                m.getLastName(),
			                m.getAge());
			    }
			}
			
			// Display a Member form to fill
			else if (input.equalsIgnoreCase("b")) { 
				System.out.println("\n*** New Member Form ***");
				System.out.println();
				
				String firstName;
				String lastName;
				int age;
				
				// Request for a first name
				do {
					System.out.println("\nPlease enter your first name: ");
					firstName = scanner.nextLine().trim();
						if (firstName.isEmpty()) {
							System.out.println("You cannot leave this field empty");
						} 
				} while(firstName.isEmpty());
				
				// Request for a last name
				do {
					System.out.println("\nPlease enter your last name:");
					lastName = scanner.nextLine().trim();
						if(lastName.isEmpty()) {
							System.out.println("You cannot leave this field empty.");
						}
				}while (lastName.isEmpty());
				
				// Request for their age
				do {
					System.out.println("\nPlease enter your age:");
					age = scanner.nextInt();
						if(age < 0 || age > 125) {
							System.out.println("Please enter a valid number between 0 and 125");
						} 
					scanner.nextLine();
				}while(age < 0 || age > 125);
				
				System.out.println("\nNew member " + firstName + " " + lastName + " has been added to the member list.");
				
				// Add a unique id number 
				String id = "" +(system.getMembers().size() +1);
				
				// saving the entered information in the file
				Member newMember = new Member(id, firstName, lastName, age);
				system.addMember(newMember);
			}
			else if (input.equalsIgnoreCase("c")) { // return to main menu 
				System.out.println("Returning to the main menu...\n\n");
			} 
			else { // show an error if the entered value is invalid
				System.out.println("Invalid input! Please try again.");
			}
		} while (!input.equalsIgnoreCase("c"));
	}
}
