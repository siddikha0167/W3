
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class D2T15W3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> students = new HashMap<>();

        while (true) {
            System.out.println("\n1. Add Student Marks");
            System.out.println("2. Update Marks");
            System.out.println("3. Search Marks");
            System.out.println("4. Highest Marks");
            System.out.println("5. Average Marks");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Display All Students");
            System.out.println("8. Exit");

            System.out.println("Enter choice:");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter Student Name:");
                    String name = sc.next();

                    System.out.println("Enter Marks:");
                    int marks = sc.nextInt();

                    students.put(name, marks);
                    System.out.println("Student marks added successfully");
                    break;

                case 2:
                    System.out.println("Enter Student Name:");
                    String updateName = sc.next();

                    if (students.containsKey(updateName)) {
                        System.out.println("Enter New Marks:");
                        int newMarks = sc.nextInt();

                        students.put(updateName, newMarks);
                        System.out.println("Marks updated successfully");
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 3:
                    System.out.println("Enter Student Name:");
                    String searchName = sc.next();

                    if (students.containsKey(searchName)) {
                        System.out.println("Marks: " + students.get(searchName));
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No student records");
                        break;
                    }

                    String highestStudent = "";
                    int highestMarks = Integer.MIN_VALUE;

                    for (Map.Entry<String, Integer> s : students.entrySet()) {
                        if (s.getValue() > highestMarks) {
                            highestMarks = s.getValue();
                            highestStudent = s.getKey();
                        }
                    }

                    System.out.println("Highest Scorer: " + highestStudent);
                    System.out.println("Highest Marks: " + highestMarks);
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No student records");
                        break;
                    }

                    int total = 0;

                    for (int m : students.values()) {
                        total += m;
                    }

                    double average = (double) total / students.size();

                    System.out.println("Average Marks: " + average);
                    break;

                case 6:
                    System.out.println("Passed Students:");

                    for (Map.Entry<String, Integer> s : students.entrySet()) {
                        if (s.getValue() >= 40) {
                            System.out.println(s.getKey() + " : " + s.getValue());
                        }
                    }
                    break;

                case 7:
                    for (Map.Entry<String, Integer> s : students.entrySet()) {
                        System.out.println(s.getKey() + " : " + s.getValue());
                    }
                    break;

                case 8:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
