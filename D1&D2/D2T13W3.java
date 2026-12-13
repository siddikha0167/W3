
import java.util.LinkedHashSet;
import java.util.Scanner;

public class D2T13W3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedHashSet<String> contacts = new LinkedHashSet<>();

        int choice;

        do {
            System.out.println("\nContact Management System");
            System.out.println("1. Add Contact");
            System.out.println("2. Remove Contact");
            System.out.println("3. Search Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Contact Name: ");
                    String name = sc.nextLine();

                    if (contacts.add(name)) {
                        System.out.println("Contact added successfully!");
                    } else {
                        System.out.println("Contact already exists!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Contact Name to Remove: ");
                    String removeName = sc.nextLine();

                    if (contacts.remove(removeName)) {
                        System.out.println("Contact removed successfully!");
                    } else {
                        System.out.println("Contact not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Contact Name to Search: ");
                    String searchName = sc.nextLine();

                    if (contacts.contains(searchName)) {
                        System.out.println("Contact found!");
                    } else {
                        System.out.println("Contact not found!");
                    }
                    break;

                case 4:
                    System.out.println("Contacts in Insertion Order:");

                    if (contacts.isEmpty()) {
                        System.out.println("No contacts available!");
                    } else {
                        for (String contact : contacts) {
                            System.out.println(contact);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Contact Management System...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
