package D2T82;


import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        ArrayList<Student> students = dao.getAllStudents();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Display All Students");
            System.out.println("2. Search Students by Department");
            System.out.println("3. Find Student with Highest Marks");
            System.out.println("4. Insert New Student");
            System.out.println("5. Exit");
            System.out.println("Enter your choice:");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    students = dao.getAllStudents();

                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : students) {
                            s.display();
                            System.out.println("----------------");
                        }
                    }
                    break;

                case 2:
                    System.out.println("Enter department:");
                    String dept = sc.nextLine();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.getDepartment().equalsIgnoreCase(dept)) {
                            s.display();
                            System.out.println("----------------");
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No students found in this department.");
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No student records available.");
                    } else {
                        Student highest = students.get(0);

                        for (Student s : students) {
                            if (s.getMarks() > highest.getMarks()) {
                                highest = s;
                            }
                        }

                        System.out.println("Student with Highest Marks:");
                        highest.display();
                    }
                    break;

                case 4:
                    System.out.println("Enter student name:");
                    String name = sc.nextLine();

                    System.out.println("Enter department:");
                    String department = sc.nextLine();

                    System.out.println("Enter marks:");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                        break;
                    }

                    Student newStudent = new Student(name, department, marks);

                    if (dao.insertStudent(newStudent)) {
                        System.out.println("Student inserted successfully.");

                        students = dao.getAllStudents();

                        System.out.println("ArrayList refreshed successfully.");
                    } else {
                        System.out.println("Student insertion failed.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting Student Management System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
