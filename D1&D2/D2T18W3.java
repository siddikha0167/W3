
import java.util.*;

public class D2T18W3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();

        while (true) {
            System.out.println("\n1. Add Registration");
            System.out.println("2. Remove Registration");
            System.out.println("3. Search Student");
            System.out.println("4. Display Registrations");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    if (students.containsKey(id)) {
                        System.out.println("Student ID already exists");
                    } else {
                        System.out.print("Enter Student Name: ");
                        String name = sc.next();
                        students.put(id, name);
                        System.out.println("Registration added successfully");
                    }
                    break;

                case 2:
                    System.out.print("Enter Student ID to remove: ");
                    int removeId = sc.nextInt();

                    if (students.containsKey(removeId)) {
                        students.remove(removeId);
                        System.out.println("Registration cancelled successfully");
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = sc.nextInt();

                    if (students.containsKey(searchId)) {
                        System.out.println("Student Name: " + students.get(searchId));
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No registrations found");
                    } else {
                        System.out.println("Student Registration Order:");
                        for (Map.Entry<Integer, String> entry : students.entrySet()) {
                            System.out.println("ID: " + entry.getKey() +
                                    " Name: " + entry.getValue());
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
