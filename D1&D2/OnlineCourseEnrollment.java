
import java.sql.*;
import java.util.Scanner;

public class OnlineCourseEnrollment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/course_db";
        String user = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            int choice;

            do {
                System.out.println("\n1. Insert Enrollment");
                System.out.println("2. Display All Enrollments");
                System.out.println("3. Search Enrollment by Email");
                System.out.println("4. Update Amount Paid");
                System.out.println("5. Delete Enrollment");
                System.out.println("6. Display Students with Pending Fees");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Course Name: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Course Fee: ");
                        double fee = sc.nextDouble();

                        System.out.print("Enter Amount Paid: ");
                        double paid = sc.nextDouble();

                        if (fee < 0 || paid < 0 || paid > fee) {
                            System.out.println("Invalid fee or amount paid.");
                            break;
                        }

                        String status = paid == fee ? "Paid" : "Pending";

                        String insert = "INSERT INTO enrollments(student_name, email, course_name, course_fee, amount_paid, status) VALUES(?,?,?,?,?,?)";
                        PreparedStatement ps1 = con.prepareStatement(insert);
                        ps1.setString(1, name);
                        ps1.setString(2, email);
                        ps1.setString(3, course);
                        ps1.setDouble(4, fee);
                        ps1.setDouble(5, paid);
                        ps1.setString(6, status);

                        ps1.executeUpdate();
                        System.out.println("Enrollment inserted successfully.");
                        break;

                    case 2:
                        Statement st1 = con.createStatement();
                        ResultSet rs1 = st1.executeQuery("SELECT * FROM enrollments");

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("enrollment_id") + " " +
                                rs1.getString("student_name") + " " +
                                rs1.getString("email") + " " +
                                rs1.getString("course_name") + " " +
                                rs1.getDouble("course_fee") + " " +
                                rs1.getDouble("amount_paid") + " " +
                                rs1.getString("status")
                            );
                        }
                        break;

                    case 3:
                        sc.nextLine();

                        System.out.print("Enter Student Email: ");
                        String searchEmail = sc.nextLine();

                        String search = "SELECT * FROM enrollments WHERE email=?";
                        PreparedStatement ps2 = con.prepareStatement(search);
                        ps2.setString(1, searchEmail);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Enrollment ID: " + rs2.getInt("enrollment_id"));
                            System.out.println("Student Name: " + rs2.getString("student_name"));
                            System.out.println("Email: " + rs2.getString("email"));
                            System.out.println("Course Name: " + rs2.getString("course_name"));
                            System.out.println("Course Fee: " + rs2.getDouble("course_fee"));
                            System.out.println("Amount Paid: " + rs2.getDouble("amount_paid"));
                            System.out.println("Status: " + rs2.getString("status"));
                        } else {
                            System.out.println("Enrollment not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Enrollment ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Amount Paid: ");
                        double newPaid = sc.nextDouble();

                        String update = "UPDATE enrollments SET amount_paid=?, status=CASE WHEN ? >= course_fee THEN 'Paid' ELSE 'Pending' END WHERE enrollment_id=? AND ? >= 0 AND ? <= course_fee";
                        PreparedStatement ps3 = con.prepareStatement(update);
                        ps3.setDouble(1, newPaid);
                        ps3.setDouble(2, newPaid);
                        ps3.setInt(3, updateId);
                        ps3.setDouble(4, newPaid);
                        ps3.setDouble(5, newPaid);

                        int updated = ps3.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Amount paid updated successfully.");
                        } else {
                            System.out.println("Enrollment not found or invalid amount.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Enrollment ID: ");
                        int deleteId = sc.nextInt();

                        String delete = "DELETE FROM enrollments WHERE enrollment_id=?";
                        PreparedStatement ps4 = con.prepareStatement(delete);
                        ps4.setInt(1, deleteId);

                        int deleted = ps4.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Enrollment deleted successfully.");
                        } else {
                            System.out.println("Enrollment not found.");
                        }
                        break;

                    case 6:
                        Statement st2 = con.createStatement();
                        ResultSet rs3 = st2.executeQuery(
                            "SELECT * FROM enrollments WHERE amount_paid < course_fee"
                        );

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("enrollment_id") + " " +
                                rs3.getString("student_name") + " " +
                                rs3.getString("email") + " " +
                                rs3.getString("course_name") + " " +
                                rs3.getDouble("course_fee") + " " +
                                rs3.getDouble("amount_paid") + " " +
                                rs3.getString("status")
                            );
                        }
                        break;

                    case 7:
                        System.out.println("Exiting Online Course Enrollment.");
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
