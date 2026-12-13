
import java.sql.*;
import java.util.Scanner;

public class SearchStudent {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "Admin@123";

        String query = "SELECT * FROM students WHERE student_id = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.print("Enter Student ID to Search: ");
            int id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nStudent Details");
                System.out.println("----------------------------");
                System.out.println("Student ID   : " + rs.getInt("student_id"));
                System.out.println("Student Name : " + rs.getString("student_name"));
                System.out.println("Email        : " + rs.getString("email"));
                System.out.println("Department   : " + rs.getString("department"));
                System.out.println("Marks        : " + rs.getDouble("marks"));

            } else {
                System.out.println("Student not found!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
