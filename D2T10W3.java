
import java.util.HashSet;
import java.util.Scanner;

public class D2T10W3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashSet<String> emails = new HashSet<>();

        int choice;

        do {
            System.out.println("\nUnique Email Management");
            System.out.println("1. Add Email");
            System.out.println("2. Search Email");
            System.out.println("3. Remove Email");
            System.out.println("4. Display All Emails");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Email Address: ");
                    String email = sc.nextLine();

                    if (emails.add(email)) {
                        System.out.println("Email added successfully!");
                    } else {
                        System.out.println("Email already exists!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Email to Search: ");
                    String searchEmail = sc.nextLine();

                    if (emails.contains(searchEmail)) {
                        System.out.println("Email found!");
                    } else {
                        System.out.println("Email not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Email to Remove: ");
                    String removeEmail = sc.nextLine();

                    if (emails.remove(removeEmail)) {
                        System.out.println("Email removed successfully!");
                    } else {
                        System.out.println("Email not found!");
                    }
                    break;

                case 4:
                    System.out.println("All Unique Email Addresses:");

                    if (emails.isEmpty()) {
                        System.out.println("No emails available!");
                    } else {
                        for (String e : emails) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Email Management...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
