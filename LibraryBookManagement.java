
import java.sql.*;
import java.util.Scanner;

public class LibraryBookManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/library_db";
        String user = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            int choice;

            do {
                System.out.println("\n1. Insert Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book by ID");
                System.out.println("4. Update Book");
                System.out.println("5. Delete Book");
                System.out.println("6. Display Available Books");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        sc.nextLine();
                        System.out.print("Enter Book Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Available Copies: ");
                        int copies = sc.nextInt();

                        String insert = "INSERT INTO books(book_name, author, price, available_copies) VALUES(?,?,?,?)";
                        PreparedStatement ps1 = con.prepareStatement(insert);
                        ps1.setString(1, name);
                        ps1.setString(2, author);
                        ps1.setDouble(3, price);
                        ps1.setInt(4, copies);

                        ps1.executeUpdate();
                        System.out.println("Book inserted successfully.");
                        break;

                    case 2:
                        Statement st1 = con.createStatement();
                        ResultSet rs1 = st1.executeQuery("SELECT * FROM books");

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("book_id") + " " +
                                rs1.getString("book_name") + " " +
                                rs1.getString("author") + " " +
                                rs1.getDouble("price") + " " +
                                rs1.getInt("available_copies")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        int searchId = sc.nextInt();

                        String search = "SELECT * FROM books WHERE book_id=?";
                        PreparedStatement ps2 = con.prepareStatement(search);
                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Book ID: " + rs2.getInt("book_id"));
                            System.out.println("Book Name: " + rs2.getString("book_name"));
                            System.out.println("Author: " + rs2.getString("author"));
                            System.out.println("Price: " + rs2.getDouble("price"));
                            System.out.println("Available Copies: " + rs2.getInt("available_copies"));
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Book ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();

                        System.out.print("Enter New Available Copies: ");
                        int newCopies = sc.nextInt();

                        String update = "UPDATE books SET price=?, available_copies=? WHERE book_id=?";
                        PreparedStatement ps3 = con.prepareStatement(update);
                        ps3.setDouble(1, newPrice);
                        ps3.setInt(2, newCopies);
                        ps3.setInt(3, updateId);

                        int updated = ps3.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Book updated successfully.");
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Book ID: ");
                        int deleteId = sc.nextInt();

                        String delete = "DELETE FROM books WHERE book_id=?";
                        PreparedStatement ps4 = con.prepareStatement(delete);
                        ps4.setInt(1, deleteId);

                        int deleted = ps4.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Book deleted successfully.");
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;

                    case 6:
                        Statement st2 = con.createStatement();
                        ResultSet rs3 = st2.executeQuery(
                            "SELECT * FROM books WHERE available_copies > 0"
                        );

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("book_id") + " " +
                                rs3.getString("book_name") + " " +
                                rs3.getString("author") + " " +
                                rs3.getDouble("price") + " " +
                                rs3.getInt("available_copies")
                            );
                        }
                        break;

                    case 7:
                        System.out.println("Exiting Library Book Management.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } while (choice != 7);

            con.close();
        } catch (SQLException e) {
            System.out.println(e);
        }

        sc.close();
    }
}
