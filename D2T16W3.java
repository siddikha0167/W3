
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class D2T16W3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> contacts = new HashMap<>();

        while (true) {
            System.out.println("\n1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Update Mobile Number");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display All Contacts");
            System.out.println("6. Check Contact Exists");
            System.out.println("7. Exit");

            System.out.println("Enter choice:");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter Contact Name:");
                    String name = sc.next();

                    if (contacts.containsKey(name)) {
                        System.out.println("Contact already exists");
                    } else {
                        System.out.println("Enter Mobile Number:");
                        String mobile = sc.next();

                        contacts.put(name, mobile);
                        System.out.println("Contact added successfully");
                    }
                    break;

                case 2:
                    System.out.println("Enter Contact Name:");
                    String searchName = sc.next();

                    if (contacts.containsKey(searchName)) {
                        System.out.println("Mobile Number: " + contacts.get(searchName));
                    } else {
                        System.out.println("Contact not found");
                    }
                    break;

                case 3:
                    System.out.println("Enter Contact Name:");
                    String updateName = sc.next();

                    if (contacts.containsKey(updateName)) {
                        System.out.println("Enter New Mobile Number:");
                        String newMobile = sc.next();

                        contacts.put(updateName, newMobile);
                        System.out.println("Mobile number updated successfully");
                    } else {
                        System.out.println("Contact not found");
                    }
                    break;

                case 4:
                    System.out.println("Enter Contact Name:");
                    String deleteName = sc.next();

                    if (contacts.containsKey(deleteName)) {
                        contacts.remove(deleteName);
                        System.out.println("Contact deleted successfully");
                    } else {
                        System.out.println("Contact not found");
                    }
                    break;

                case 5:
                    if (contacts.isEmpty()) {
                        System.out.println("No contacts available");
                    } else {
                        System.out.println("Contact Name : Mobile Number");

                        for (Map.Entry<String, String> c : contacts.entrySet()) {
                            System.out.println(c.getKey() + " : " + c.getValue());
                        }
                    }
                    break;

                case 6:
                    System.out.println("Enter Contact Name:");
                    String checkName = sc.next();

                    if (contacts.containsKey(checkName)) {
                        System.out.println("Contact already exists");
                    } else {
                        System.out.println("Contact does not exist");
                    }
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
