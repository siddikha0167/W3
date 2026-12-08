
import java.util.*;

public class D2T23W3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<String> history = new Stack<>();

        String currentPage = null;

        while (true) {
            System.out.println("\n1. Visit New URL");
            System.out.println("2. Back");
            System.out.println("3. Display Current Page");
            System.out.println("4. Display Navigation History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter URL: ");
                    String url = sc.nextLine();

                    if (currentPage != null) {
                        history.push(currentPage);
                    }

                    currentPage = url;
                    System.out.println("Visited: " + currentPage);
                    break;

                case 2:
                    if (history.isEmpty()) {
                        System.out.println("No previous page available");
                    } else {
                        currentPage = history.pop();
                        System.out.println("Back to: " + currentPage);
                    }
                    break;

                case 3:
                    if (currentPage == null) {
                        System.out.println("No page visited yet");
                    } else {
                        System.out.println("Current Page: " + currentPage);
                    }
                    break;

                case 4:
                    if (history.isEmpty()) {
                        System.out.println("No previous navigation history");
                    } else {
                        System.out.println("Navigation History:");

                        for (String page : history) {
                            System.out.println(page);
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
