
import java.sql.*;
import java.util.Scanner;

public class VehicleServiceManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/vehicle_db";
        String user = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            int choice;

            do {
                System.out.println("\n1. Register Vehicle Service");
                System.out.println("2. Display All Service Records");
                System.out.println("3. Search by Vehicle Number");
                System.out.println("4. Update Service Status");
                System.out.println("5. Update Service Charges");
                System.out.println("6. Delete Completed Service Records");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Vehicle Number: ");
                        String number = sc.nextLine();

                        System.out.print("Enter Vehicle Model: ");
                        String model = sc.nextLine();

                        System.out.print("Enter Service Type: ");
                        String type = sc.nextLine();

                        System.out.print("Enter Service Charge: ");
                        double charge = sc.nextDouble();

                        if (charge < 0) {
                            System.out.println("Service charge cannot be negative.");
                            break;
                        }

                        sc.nextLine();
                        System.out.print("Enter Service Status: ");
                        String status = sc.nextLine();

                        String insert = "INSERT INTO vehicle_services(customer_name, vehicle_number, vehicle_model, service_type, service_charge, service_status) VALUES(?,?,?,?,?,?)";

                        PreparedStatement ps1 = con.prepareStatement(insert);
                        ps1.setString(1, name);
                        ps1.setString(2, number);
                        ps1.setString(3, model);
                        ps1.setString(4, type);
                        ps1.setDouble(5, charge);
                        ps1.setString(6, status);

                        ps1.executeUpdate();
                        System.out.println("Vehicle service registered successfully.");
                        break;

                    case 2:
                        Statement st1 = con.createStatement();
                        ResultSet rs1 = st1.executeQuery("SELECT * FROM vehicle_services");

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("service_id") + " " +
                                rs1.getString("customer_name") + " " +
                                rs1.getString("vehicle_number") + " " +
                                rs1.getString("vehicle_model") + " " +
                                rs1.getString("service_type") + " " +
                                rs1.getDouble("service_charge") + " " +
                                rs1.getString("service_status")
                            );
                        }
                        break;

                    case 3:
                        sc.nextLine();

                        System.out.print("Enter Vehicle Number: ");
                        String searchNumber = sc.nextLine();

                        String search = "SELECT * FROM vehicle_services WHERE vehicle_number=?";
                        PreparedStatement ps2 = con.prepareStatement(search);
                        ps2.setString(1, searchNumber);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Service ID: " + rs2.getInt("service_id"));
                            System.out.println("Customer Name: " + rs2.getString("customer_name"));
                            System.out.println("Vehicle Number: " + rs2.getString("vehicle_number"));
                            System.out.println("Vehicle Model: " + rs2.getString("vehicle_model"));
                            System.out.println("Service Type: " + rs2.getString("service_type"));
                            System.out.println("Service Charge: " + rs2.getDouble("service_charge"));
                            System.out.println("Service Status: " + rs2.getString("service_status"));
                        } else {
                            System.out.println("Vehicle service record not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Service ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Service Status: ");
                        String newStatus = sc.nextLine();

                        String updateStatus = "UPDATE vehicle_services SET service_status=? WHERE service_id=?";
                        PreparedStatement ps3 = con.prepareStatement(updateStatus);
                        ps3.setString(1, newStatus);
                        ps3.setInt(2, updateId);

                        int updatedStatus = ps3.executeUpdate();

                        if (updatedStatus > 0) {
                            System.out.println("Service status updated successfully.");
                        } else {
                            System.out.println("Service record not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Service ID: ");
                        int chargeId = sc.nextInt();

                        System.out.print("Enter New Service Charge: ");
                        double newCharge = sc.nextDouble();

                        if (newCharge < 0) {
                            System.out.println("Service charge cannot be negative.");
                            break;
                        }

                        String updateCharge = "UPDATE vehicle_services SET service_charge=? WHERE service_id=?";
                        PreparedStatement ps4 = con.prepareStatement(updateCharge);
                        ps4.setDouble(1, newCharge);
                        ps4.setInt(2, chargeId);

                        int updatedCharge = ps4.executeUpdate();

                        if (updatedCharge > 0) {
                            System.out.println("Service charge updated successfully.");
                        } else {
                            System.out.println("Service record not found.");
                        }
                        break;

                    case 6:
                        String delete = "DELETE FROM vehicle_services WHERE LOWER(service_status)='completed'";
                        PreparedStatement ps5 = con.prepareStatement(delete);

                        int deleted = ps5.executeUpdate();

                        System.out.println(deleted + " completed service record(s) deleted.");
                        break;

                    case 7:
                        System.out.println("Exiting Vehicle Service Management.");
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
