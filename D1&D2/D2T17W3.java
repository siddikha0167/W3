
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Product {
    private String name;
    private double price;
    private int stock;

    Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void display() {
        System.out.println(name + " " + price + " " + stock);
    }
}

public class D2T17W3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Product> products = new HashMap<>();

        while (true) {
            System.out.println("\n1. Add Product");
            System.out.println("2. Update Stock");
            System.out.println("3. Search Product");
            System.out.println("4. Display Low Stock Products");
            System.out.println("5. Calculate Inventory Value");
            System.out.println("6. Display All Products");
            System.out.println("7. Exit");

            System.out.println("Enter choice:");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter Product ID:");
                    int id = sc.nextInt();

                    if (products.containsKey(id)) {
                        System.out.println("Product ID already exists");
                        break;
                    }

                    System.out.println("Enter Product Name:");
                    String name = sc.next();

                    System.out.println("Enter Price:");
                    double price = sc.nextDouble();

                    System.out.println("Enter Stock Quantity:");
                    int stock = sc.nextInt();

                    products.put(id, new Product(name, price, stock));
                    System.out.println("Product added successfully");
                    break;

                case 2:
                    System.out.println("Enter Product ID:");
                    int updateId = sc.nextInt();

                    if (products.containsKey(updateId)) {
                        System.out.println("Enter New Stock Quantity:");
                        int newStock = sc.nextInt();

                        products.get(updateId).setStock(newStock);
                        System.out.println("Stock updated successfully");
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 3:
                    System.out.println("Enter Product ID:");
                    int searchId = sc.nextInt();

                    if (products.containsKey(searchId)) {
                        System.out.println("Product Details:");
                        products.get(searchId).display();
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 4:
                    System.out.println("Products with stock below 10:");

                    for (Map.Entry<Integer, Product> p : products.entrySet()) {
                        if (p.getValue().getStock() < 10) {
                            System.out.print("ID: " + p.getKey() + " ");
                            p.getValue().display();
                        }
                    }
                    break;

                case 5:
                    double total = 0;

                    for (Product p : products.values()) {
                        total += p.getPrice() * p.getStock();
                    }

                    System.out.println("Total Inventory Value: " + total);
                    break;

                case 6:
                    System.out.println("ID Name Price Stock");

                    for (Map.Entry<Integer, Product> p : products.entrySet()) {
                        System.out.print(p.getKey() + " ");
                        p.getValue().display();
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
