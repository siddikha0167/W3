
import java.util.*;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class D2T14W3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Employee> employees = new HashMap<>();

        int choice;

        do {
            System.out.println("\n1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Salary");
            System.out.println("4. Remove Employee");
            System.out.println("5. Display Employees Earning Above 50000");
            System.out.println("6. Display All Employees");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    employees.put(id, new Employee(name, salary));
                    System.out.println("Employee added successfully.");
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    if (employees.containsKey(searchId)) {
                        Employee e = employees.get(searchId);
                        System.out.println("Employee Name: " + e.name);
                        System.out.println("Salary: " + e.salary);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    if (employees.containsKey(updateId)) {
                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();

                        employees.get(updateId).salary = newSalary;
                        System.out.println("Salary updated successfully.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int removeId = sc.nextInt();

                    if (employees.remove(removeId) != null) {
                        System.out.println("Employee removed successfully.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 5:
                    System.out.println("Employees earning above Rs.50000:");

                    for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
                        Employee e = entry.getValue();

                        if (e.salary > 50000) {
                            System.out.println("ID: " + entry.getKey()
                                    + ", Name: " + e.name
                                    + ", Salary: " + e.salary);
                        }
                    }
                    break;

                case 6:
                    for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
                        Employee e = entry.getValue();

                        System.out.println("ID: " + entry.getKey()
                                + ", Name: " + e.name
                                + ", Salary: " + e.salary);
                    }
                    break;

                case 7:
                    System.out.println("Exiting Employee Salary Management.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);

        sc.close();
    }
}
