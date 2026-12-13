
import java.util.HashSet;
import java.util.Scanner;

public class D2T11W3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashSet<Integer> students = new HashSet<>();

        int choice;

        do {
            System.out.println("\nOnline Examination Registration");
            System.out.println("1. Register Student");
            System.out.println("2. Check Student Registration");
            System.out.println("3. Remove Registration");
            System.out.println("4. Display Total Participants");
            System.out.println("5. Display All Registered Students");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    if (students.add(id)) {
                        System.out.println("Student registered successfully!");
                    } else {
                        System.out.println("Student is already registered!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Student ID to Search: ");
                    int searchId = sc.nextInt();

                    if (students.contains(searchId)) {
                        System.out.println("Student is registered!");
                    } else {
                        System.out.println("Student is not registered!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to Remove: ");
                    int removeId = sc.nextInt();

                    if (students.remove(removeId)) {
                        System.out.println("Registration cancelled successfully!");
                    } else {
                        System.out.println("Student registration not found!");
                    }
                    break;

                case 4:
                    System.out.println("Total Number of Participants: " + students.size());
                    break;

                case 5:
                    System.out.println("Registered Student IDs: " + students);
                    break;

                case 6:
                    System.out.println("Exiting Examination Registration...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
