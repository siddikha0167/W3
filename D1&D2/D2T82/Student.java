package D2T82;


public class Student {
    private int studentId;
    private String studentName;
    private String department;
    private double marks;

    public Student() {
    }

    public Student(String studentName, String department, double marks) {
        this.studentName = studentName;
        this.department = department;
        this.marks = marks;
    }

    public Student(int studentId, String studentName, String department, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }

    public void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
    }
}
