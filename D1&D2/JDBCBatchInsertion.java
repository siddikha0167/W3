
import java.sql.*;
import java.util.Scanner;

public class JDBCBatchInsertion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "your_password";

        String query = "INSERT INTO employees(employee_name, department, salary) VALUES(?,?,?)";

        int successCount = 0;

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(query);

            System.out.println("Enter number of employees (minimum 10):");
            int n = sc.nextInt();
            sc.nextLine();

            if (n < 10) {
                System.out.println("Please enter at least 10 employees.");
                con.close();
                sc.close();
                return;
            }

            for (int i = 1; i <= n; i++) {
                System.out.println("Enter details of employee " + i);

                System.out.println("Enter employee name:");
                String name = sc.nextLine();

                System.out.println("Enter department:");
                String department = sc.nextLine();

                System.out.println("Enter salary:");
                double salary = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, department);
                ps.setDouble(3, salary);

                ps.addBatch();
            }

            try {
                int[] results = ps.executeBatch();

                for (int result : results) {
                    if (result == Statement.SUCCESS_NO_INFO ||
                        result > 0) {
                        successCount++;
                    }
                }

                System.out.println("Batch insertion completed.");
                System.out.println("Successfully processed records: " + successCount);

            } catch (BatchUpdateException e) {
                int[] results = e.getUpdateCounts();

                for (int result : results) {
                    if (result == Statement.SUCCESS_NO_INFO ||
                        result > 0) {
                        successCount++;
                    }
                }

                System.out.println("Batch execution failed.");
                System.out.println("Successfully processed records: " + successCount);
                System.out.println("Error: " + e.getMessage());
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
