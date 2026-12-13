
import java.sql.*;
import java.util.Scanner;

public class EmployeeDepartmentFiltering {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            int choice;

            do {
                System.out.println("\n1. Display Employees by Department");
                System.out.println("2. Display Employees Earning Above 40000");
                System.out.println("3. Display Employees Earning Between 30000 and 60000");
                System.out.println("4. Display Employees Sorted by Salary");
                System.out.println("5. Display Top 5 Highest-Paid Employees");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Department Name: ");
                        String department = sc.nextLine();

                        String query1 = "SELECT * FROM employees WHERE department=?";
                        PreparedStatement ps1 = con.prepareStatement(query1);
                        ps1.setString(1, department);

                        ResultSet rs1 = ps1.executeQuery();

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("employee_id") + " " +
                                rs1.getString("employee_name") + " " +
                                rs1.getString("designation") + " " +
                                rs1.getString("department") + " " +
                                rs1.getDouble("salary")
                            );
                        }
                        break;

                    case 2:
                        String query2 = "SELECT * FROM employees WHERE salary > ?";
                        PreparedStatement ps2 = con.prepareStatement(query2);
                        ps2.setDouble(1, 40000);

                        ResultSet rs2 = ps2.executeQuery();

                        while (rs2.next()) {
                            System.out.println(
                                rs2.getInt("employee_id") + " " +
                                rs2.getString("employee_name") + " " +
                                rs2.getString("designation") + " " +
                                rs2.getString("department") + " " +
                                rs2.getDouble("salary")
                            );
                        }
                        break;

                    case 3:
                        String query3 = "SELECT * FROM employees WHERE salary BETWEEN ? AND ?";
                        PreparedStatement ps3 = con.prepareStatement(query3);
                        ps3.setDouble(1, 30000);
                        ps3.setDouble(2, 60000);

                        ResultSet rs3 = ps3.executeQuery();

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("employee_id") + " " +
                                rs3.getString("employee_name") + " " +
                                rs3.getString("designation") + " " +
                                rs3.getString("department") + " " +
                                rs3.getDouble("salary")
                            );
                        }
                        break;

                    case 4:
                        String query4 = "SELECT * FROM employees ORDER BY salary ASC";
                        PreparedStatement ps4 = con.prepareStatement(query4);

                        ResultSet rs4 = ps4.executeQuery();

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("employee_id") + " " +
                                rs4.getString("employee_name") + " " +
                                rs4.getString("designation") + " " +
                                rs4.getString("department") + " " +
                                rs4.getDouble("salary")
                            );
                        }
                        break;

                    case 5:
                        String query5 = "SELECT * FROM employees ORDER BY salary DESC LIMIT ?";
                        PreparedStatement ps5 = con.prepareStatement(query5);
                        ps5.setInt(1, 5);

                        ResultSet rs5 = ps5.executeQuery();

                        while (rs5.next()) {
                            System.out.println(
                                rs5.getInt("employee_id") + " " +
                                rs5.getString("employee_name") + " " +
                                rs5.getString("designation") + " " +
                                rs5.getString("department") + " " +
                                rs5.getDouble("salary")
                            );
                        }
                        break;

                    case 6:
                        System.out.println("Exiting Employee Department Filtering.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 6);

            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }

        sc.close();
    }
}
