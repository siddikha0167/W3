
import java.util.*;

public class D2T22W3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<String> operations = new Stack<>();

        while (true) {
            System.out.println("\n1. Perform New Operation");
            System.out.println("2. Undo Operation");
            System.out.println("3. Display Operation History");
            System.out.println("4. Display Last Operation");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Operation: ");
                    String operation = sc.nextLine();
                    operations.push(operation);
                    System.out.println("Operation performed successfully");
                    break;

                case 2:
                    if (operations.isEmpty()) {
                        System.out.println("No operations available to undo");
                    } else {
                        String undo = operations.pop();
                        System.out.println("Undo Operation: " + undo);
                    }
                    break;

                case 3:
                    if (operations.isEmpty()) {
                        System.out.println("No operation history found");
                    } else {
                        System.out.println("Current Operation History:");
                        for (String op : operations) {
                            System.out.println(op);
                        }
                    }
                    break;

                case 4:
                    if (operations.isEmpty()) {
                        System.out.println("No operations available");
                    } else {
                        System.out.println("Last Performed Operation: " + operations.peek());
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
