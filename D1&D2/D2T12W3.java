
import java.util.TreeSet;
import java.util.Scanner;

public class D2T12W3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TreeSet<String> categories = new TreeSet<>();

        int choice;

        do {
            System.out.println("\nProduct Category Management");
            System.out.println("1. Add Category");
            System.out.println("2. Display Categories");
            System.out.println("3. Search Category");
            System.out.println("4. Remove Category");
            System.out.println("5. Display First and Last Category");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Category Name: ");
                    String category = sc.nextLine();

                    if (categories.add(category)) {
                        System.out.println("Category added successfully!");
                    } else {
                        System.out.println("Category already exists!");
                    }
                    break;

                case 2:
                    System.out.println("Product Categories: " + categories);
                    break;

                case 3:
                    System.out.print("Enter Category to Search: ");
                    String searchCategory = sc.nextLine();

                    if (categories.contains(searchCategory)) {
                        System.out.println("Category found!");
                    } else {
                        System.out.println("Category not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Category to Remove: ");
                    String removeCategory = sc.nextLine();

                    if (categories.remove(removeCategory)) {
                        System.out.println("Category removed successfully!");
                    } else {
                        System.out.println("Category not found!");
                    }
                    break;

                case 5:
                    if (!categories.isEmpty()) {
                        System.out.println("First Category: " + categories.first());
                        System.out.println("Last Category: " + categories.last());
                    } else {
                        System.out.println("No categories available!");
                    }
                    break;

                case 6:
                    System.out.println("Exiting Category Management...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
