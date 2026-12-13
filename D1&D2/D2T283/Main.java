package D2T283;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        HashMap<Integer, Product> products = dao.getAllProducts();

        while (true) {
            System.out.println("\n--- Product Inventory Management ---");
            System.out.println("1. Display All Products");
            System.out.println("2. Search Product by ID");
            System.out.println("3. Display Low Stock Products");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. Exit");
            System.out.println("Enter your choice:");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    products = dao.getAllProducts();

                    if (products.isEmpty()) {
                        System.out.println("No products found.");
                    } else {
                        for (Map.Entry<Integer, Product> entry : products.entrySet()) {
                            entry.getValue().display();
                            System.out.println("----------------");
                        }
                    }
                    break;

                case 2:
                    System.out.println("Enter product ID:");
                    int id = sc.nextInt();

                    Product p = products.get(id);

                    if (p != null) {
                        p.display();
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    boolean found = false;

                    for (Map.Entry<Integer, Product> entry : products.entrySet()) {
                        Product product = entry.getValue();

                        if (product.getQuantity() < 10) {
                            product.display();
                            System.out.println("----------------");
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No low stock products found.");
                    }
                    break;

                case 4:
                    System.out.println("Enter product ID:");
                    int updateId = sc.nextInt();

                    if (!products.containsKey(updateId)) {
                        System.out.println("Product not found.");
                        break;
                    }

                    System.out.println("Enter new quantity:");
                    int quantity = sc.nextInt();

                    if (quantity < 0) {
                        System.out.println("Quantity cannot be negative.");
                        break;
                    }

                    if (dao.updateQuantity(updateId, quantity)) {
                        products = dao.getAllProducts();
                        System.out.println("Quantity updated successfully.");
                        System.out.println("HashMap synchronized successfully.");
                    } else {
                        System.out.println("Quantity update failed.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting Product Inventory Management.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

