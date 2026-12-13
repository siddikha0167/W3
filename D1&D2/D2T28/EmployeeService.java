package D2T28;


import java.util.List;

public class EmployeeService {
    private EmployeeDAO dao = new EmployeeDAO();

    public boolean addEmployee(Employee emp) {
        if (emp.getEmployeeName() == null ||
            emp.getEmployeeName().trim().isEmpty() ||
            emp.getDepartment() == null ||
            emp.getDepartment().trim().isEmpty() ||
            emp.getSalary() <= 0) {
            System.out.println("Invalid employee details.");
            return false;
        }

        return dao.insertEmployee(emp);
    }

    public List<Employee> getAllEmployees() {
        return dao.getAllEmployees();
    }

    public Employee getEmployeeById(int id) {
        if (id <= 0) {
            return null;
        }

        return dao.searchEmployee(id);
    }

    public boolean updateEmployeeSalary(int id, double salary) {
        if (id <= 0 || salary <= 0) {
            System.out.println("Invalid ID or salary.");
            return false;
        }

        return dao.updateSalary(id, salary);
    }

    public boolean removeEmployee(int id) {
        if (id <= 0) {
            return false;
        }

        return dao.deleteEmployee(id);
    }
}
