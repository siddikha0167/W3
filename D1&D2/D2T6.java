
import java.util.ArrayList;
import java.util.Scanner;

class Product {
    private String name;
    private double price;
    private int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotal() {
        return price * quantity;
    }

    public void display() {
        System.out.println(name + " " + price + " " + quantity + " " + getTotal());
    }
}

public class D2T6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Quantity");
            System.out.println("4. Calculate Total Amount");
            System.out.println("5. Display Cart");
            System.out.println("6. Exit");

            System.out.println("Enter choice:");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter Product Name:");
                    String name = sc.next();

                    System.out.println("Enter Price:");
                    double price = sc.nextDouble();

                    System.out.println("Enter Quantity:");
                    int quantity = sc.nextInt();

                    cart.add(new Product(name, price, quantity));
                    System.out.println("Product added successfully");
                    break;

                case 2:
                    System.out.println("Enter Product Name to remove:");
                    String removeName = sc.next();

                    boolean found = false;

                    for (int i = 0; i < cart.size(); i++) {
                        if (cart.get(i).getName().equalsIgnoreCase(removeName)) {
                            cart.remove(i);
                            System.out.println("Product removed successfully");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product not found");
                    }
                    break;

                case 3:
                    System.out.println("Enter Product Name:");
                    String updateName = sc.next();

                    found = false;

                    for (Product p : cart) {
                        if (p.getName().equalsIgnoreCase(updateName)) {
                            System.out.println("Enter new quantity:");
                            int newQuantity = sc.nextInt();

                            p.setQuantity(newQuantity);
                            System.out.println("Quantity updated successfully");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product not found");
                    }
                    break;

                case 4:
                    double total = 0;

                    for (Product p : cart) {
                        total += p.getTotal();
                    }

                    System.out.println("Total Cart Amount: " + total);
                    break;

                case 5:
                    System.out.println("Name Price Quantity Total");

                    for (Product p : cart) {
                        p.display();
                    }
                    break;

                case 6:
                    System.out.println("Thank you for shopping!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
