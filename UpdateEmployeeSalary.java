
import java.sql.*;
import java.util.Scanner;

public class UpdateEmployeeSalary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "Admin@123";

        String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee salary updated successfully!");
                System.out.println("Number of rows affected: " + rows);
            } else {
                System.out.println("Employee not found! Salary not updated.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
