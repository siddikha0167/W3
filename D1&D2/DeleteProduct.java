
import java.sql.*;
import java.util.Scanner;

public class DeleteProduct {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = "root";
        String password = "Admin@123";

        String deleteQuery = "DELETE FROM products WHERE product_id = ?";
        String selectQuery = "SELECT * FROM products";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.print("Enter Product ID to Delete: ");
            int id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(deleteQuery);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product not found!");
            }

            System.out.println("Number of rows affected: " + rows);

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(selectQuery);

            System.out.println("\nRemaining Product Details");
            System.out.println("----------------------------------------------------------");
            System.out.printf("%-5s %-15s %-15s %-10s %-10s%n",
                    "ID", "Name", "Category", "Price", "Quantity");
            System.out.println("----------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d %-15s %-15s %-10.2f %-10d%n",
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"));
            }

            rs.close();
            st.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
