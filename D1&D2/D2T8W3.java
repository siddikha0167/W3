
import java.util.LinkedList;
import java.util.Scanner;

public class D2T8W3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<String> history = new LinkedList<>();

        int choice;

        do {
            System.out.println("\nBrowser History Management");
            System.out.println("1. Visit Website");
            System.out.println("2. Display Browsing History");
            System.out.println("3. Remove a URL");
            System.out.println("4. Recently Visited Website");
            System.out.println("5. Clear Browsing History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Website URL: ");
                    String url = sc.nextLine();

                    history.add(url);
                    System.out.println("Website visited successfully!");
                    break;

                case 2:
                    System.out.println("Browsing History: " + history);
                    break;

                case 3:
                    System.out.print("Enter URL to Remove: ");
                    String removeUrl = sc.nextLine();

                    if (history.remove(removeUrl)) {
                        System.out.println("URL removed successfully!");
                    } else {
                        System.out.println("URL not found!");
                    }
                    break;

                case 4:
                    if (!history.isEmpty()) {
                        System.out.println("Recently Visited Website: " + history.getLast());
                    } else {
                        System.out.println("Browsing history is empty!");
                    }
                    break;

                case 5:
                    history.clear();
                    System.out.println("Complete browsing history cleared!");
                    break;

                case 6:
                    System.out.println("Exiting Browser History Management...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
