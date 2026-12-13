
import java.sql.*;
import java.util.Scanner;

public class StudentInsertion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "Admin@123";

        String query = "INSERT INTO students(student_name,email,department,marks) VALUES(?,?,?,?)";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(query);

            for (int i = 1; i <= 5; i++) {

                System.out.println("Enter details of Student " + i);

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Student record inserted successfully!");
                } else {
                    System.out.println("Failed to insert student record.");
                }
            }

            con.close();
            ps.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
