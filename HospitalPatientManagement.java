
import java.sql.*;
import java.util.Scanner;

public class HospitalPatientManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String user = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            int choice;

            do {
                System.out.println("\n1. Register Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient by ID");
                System.out.println("4. Update Doctor Name and Consultation Fee");
                System.out.println("5. Delete Patient");
                System.out.println("6. Display Patients by Doctor");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Patient Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Disease: ");
                        String disease = sc.nextLine();

                        System.out.print("Enter Doctor Name: ");
                        String doctor = sc.nextLine();

                        System.out.print("Enter Consultation Fee: ");
                        double fee = sc.nextDouble();

                        String insert = "INSERT INTO patients(patient_name, age, disease, doctor_name, consultation_fee) VALUES(?,?,?,?,?)";
                        PreparedStatement ps1 = con.prepareStatement(insert);
                        ps1.setString(1, name);
                        ps1.setInt(2, age);
                        ps1.setString(3, disease);
                        ps1.setString(4, doctor);
                        ps1.setDouble(5, fee);

                        ps1.executeUpdate();
                        System.out.println("Patient registered successfully.");
                        break;

                    case 2:
                        Statement st1 = con.createStatement();
                        ResultSet rs1 = st1.executeQuery("SELECT * FROM patients");

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("patient_id") + " " +
                                rs1.getString("patient_name") + " " +
                                rs1.getInt("age") + " " +
                                rs1.getString("disease") + " " +
                                rs1.getString("doctor_name") + " " +
                                rs1.getDouble("consultation_fee")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter Patient ID: ");
                        int searchId = sc.nextInt();

                        String search = "SELECT * FROM patients WHERE patient_id=?";
                        PreparedStatement ps2 = con.prepareStatement(search);
                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Patient ID: " + rs2.getInt("patient_id"));
                            System.out.println("Patient Name: " + rs2.getString("patient_name"));
                            System.out.println("Age: " + rs2.getInt("age"));
                            System.out.println("Disease: " + rs2.getString("disease"));
                            System.out.println("Doctor Name: " + rs2.getString("doctor_name"));
                            System.out.println("Consultation Fee: " + rs2.getDouble("consultation_fee"));
                        } else {
                            System.out.println("Patient not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Patient ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Doctor Name: ");
                        String newDoctor = sc.nextLine();

                        System.out.print("Enter New Consultation Fee: ");
                        double newFee = sc.nextDouble();

                        String update = "UPDATE patients SET doctor_name=?, consultation_fee=? WHERE patient_id=?";
                        PreparedStatement ps3 = con.prepareStatement(update);
                        ps3.setString(1, newDoctor);
                        ps3.setDouble(2, newFee);
                        ps3.setInt(3, updateId);

                        int updated = ps3.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Patient record updated successfully.");
                        } else {
                            System.out.println("Patient not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Patient ID: ");
                        int deleteId = sc.nextInt();

                        String delete = "DELETE FROM patients WHERE patient_id=?";
                        PreparedStatement ps4 = con.prepareStatement(delete);
                        ps4.setInt(1, deleteId);

                        int deleted = ps4.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Patient record deleted successfully.");
                        } else {
                            System.out.println("Patient not found.");
                        }
                        break;

                    case 6:
                        sc.nextLine();

                        System.out.print("Enter Doctor Name: ");
                        String searchDoctor = sc.nextLine();

                        String doctorQuery = "SELECT * FROM patients WHERE doctor_name=?";
                        PreparedStatement ps5 = con.prepareStatement(doctorQuery);
                        ps5.setString(1, searchDoctor);

                        ResultSet rs3 = ps5.executeQuery();

                        boolean found = false;

                        while (rs3.next()) {
                            found = true;

                            System.out.println(
                                rs3.getInt("patient_id") + " " +
                                rs3.getString("patient_name") + " " +
                                rs3.getInt("age") + " " +
                                rs3.getString("disease") + " " +
                                rs3.getString("doctor_name") + " " +
                                rs3.getDouble("consultation_fee")
                            );
                        }

                        if (!found) {
                            System.out.println("No patients found for this doctor.");
                        }
                        break;

                    case 7:
                        System.out.println("Exiting Hospital Patient Management.");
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
