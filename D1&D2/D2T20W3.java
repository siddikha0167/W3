
import java.util.*;

public class D2T20W3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<String> customers = new LinkedList<>();

        while (true) {
            System.out.println("\n1. Add Customer Token");
            System.out.println("2. Process Customer");
            System.out.println("3. Display Next Customer");
            System.out.println("4. Display Pending Tokens");
            System.out.println("5. Display Total Pending Customers");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    customers.offer(name);
                    System.out.println("Customer token added successfully");
                    break;

                case 2:
                    if (customers.isEmpty()) {
                        System.out.println("No customers to process");
                    } else {
                        String processed = customers.poll();
                        System.out.println("Processed Customer: " + processed);
                    }
                    break;

                case 3:
                    if (customers.isEmpty()) {
                        System.out.println("No pending customers");
                    } else {
                        System.out.println("Next Customer: " + customers.peek());
                    }
                    break;

                case 4:
                    if (customers.isEmpty()) {
                        System.out.println("No pending tokens");
                    } else {
                        System.out.println("Pending Customer Tokens:");
                        for (String customer : customers) {
                            System.out.println(customer);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Total Pending Customers: " + customers.size());
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
