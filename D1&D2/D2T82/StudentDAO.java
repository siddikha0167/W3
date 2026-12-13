package D2T82;


import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> students = new ArrayList<>();

        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getDouble("marks")
                );

                students.add(s);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return students;
    }

    public boolean insertStudent(Student s) {
        String query = "INSERT INTO students(student_name, department, marks) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getDepartment());
            ps.setDouble(3, s.getMarks());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
