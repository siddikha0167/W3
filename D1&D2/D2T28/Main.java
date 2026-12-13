package D2T28;


import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Insert Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.println("Enter your choice:");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter employee name:");
                    String name = sc.nextLine();

                    System.out.println("Enter department:");
                    String department = sc.nextLine();

                    System.out.println("Enter salary:");
                    double salary = sc.nextDouble();

                    Employee emp = new Employee(name, department, salary);

                    if (service.addEmployee(emp)) {
                        System.out.println("Employee inserted successfully.");
                    } else {
                        System.out.println("Employee insertion failed.");
                    }
                    break;

                case 2:
                    List<Employee> employees = service.getAllEmployees();

                    if (employees.isEmpty()) {
                        System.out.println("No employees found.");
                    } else {
                        for (Employee e : employees) {
                            e.display();
                            System.out.println("----------------");
                        }
                    }
                    break;

                case 3:
                    System.out.println("Enter employee ID:");
                    int searchId = sc.nextInt();

                    Employee found = service.getEmployeeById(searchId);

                    if (found != null) {
                        found.display();
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 4:
                    System.out.println("Enter employee ID:");
                    int updateId = sc.nextInt();

                    System.out.println("Enter new salary:");
                    double newSalary = sc.nextDouble();

                    if (service.updateEmployeeSalary(updateId, newSalary)) {
                        System.out.println("Salary updated successfully.");
                    } else {
                        System.out.println("Salary update failed.");
                    }
                    break;

                case 5:
                    System.out.println("Enter employee ID:");
                    int deleteId = sc.nextInt();

                    if (service.removeEmployee(deleteId)) {
                        System.out.println("Employee deleted successfully.");
                    } else {
                        System.out.println("Employee deletion failed.");
                    }
                    break;

                case 6:
                    System.out.println("Exiting Employee Management System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
