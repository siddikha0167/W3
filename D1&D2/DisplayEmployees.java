 
import java.sql.*;

public class DisplayEmployees {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "Admin@123";

        String query = "SELECT * FROM employees";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, password);

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("Employee Details");
            System.out.println("----------------------------------------------------------");
            System.out.printf("%-5s %-15s %-15s %-12s %-10s%n",
                    "ID", "Name", "Designation", "Department", "Salary");
            System.out.println("----------------------------------------------------------");

            while (rs.next()) {

                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                String designation = rs.getString("designation");
                String department = rs.getString("department");
                double salary = rs.getDouble("salary");

                System.out.printf("%-5d %-15s %-15s %-12s %.2f%n",
                        id, name, designation, department, salary);
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

