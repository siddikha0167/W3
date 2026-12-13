import java.util.ArrayList;
import java.util.Scanner;

public class D2T5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Student> sa=new ArrayList<>();
        Student student=new Student();
        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Students Above 80 Marks");
            System.out.println("7. Exit");

            System.out.println("Enter choice:");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter ID:");
                    int id = sc.nextInt();

                    System.out.println("Enter Name:");
                    String name = sc.next();

                    System.out.println("Enter Department:");
                    String dept = sc.next();

                    System.out.println("Enter Marks:");
                    int marks = sc.nextInt();

                    sa.add(new Student(id, name, dept, marks));
                    System.out.println("Student added successfully");
                    break;

                case 2:
                    for (Student s : sa) {
                        s.display();
                    }
                    break;

                case 3:
                    System.out.println("Enter Student ID:");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Student s : sa) {
                        if (s.getId() == searchId) {
                            s.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    System.out.println("Enter Student ID:");
                    int updateId = sc.nextInt();

                    found = false;

                    for (Student s : sa) {
                        if (s.getId() == updateId) {
                            System.out.println("Enter new marks:");
                            int newMarks = sc.nextInt();
                            s.setMarks(newMarks);
                            System.out.println("Marks updated successfully");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found");
                    }
                    break;

                case 5:
                    System.out.println("Enter Student ID:");
                    int deleteId = sc.nextInt();

                    found = false;

                    for (int i = 0; i < sa.size(); i++) {
                        if (sa.get(i).getId() == deleteId) {
                            sa.remove(i);
                            System.out.println("Student deleted successfully");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found");
                    }
                    break;

                case 6:
                    for (Student s : sa) {
                        if (s.getMarks() > 80) {
                            s.display();
                        }
                    }
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
class Student{
    private int id;
    private String name;
    private String department;
    private int marks;

    Student(){

    }
    Student(int id,String name,String dept,int marks){
        this.id=id;
        this.name=name;
        this.department=dept;
        this.marks=marks;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDepartment() {
        return department;
    }
    public int getMarks() {
        return marks;
    }
    public void setMarks(int marks){
        this.marks=marks;
    }
    public void display(){
        System.out.println(id+"\n"+name+ "\n"+department+"\n"+marks);
    }
}