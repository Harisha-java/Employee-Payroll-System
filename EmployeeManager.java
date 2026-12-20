import java.util.ArrayList;
import java.util.List;
public class EmployeeManager {
    private List<Employee> employees = new ArrayList<>();
    public void addEmployee(Employee employee) {
        if (findEmployee(employee.getEmployeeId()) == null) {
            employees.add(employee);
            System.out.println("Employee added successfully!");
        }
    }
    public Employee findEmployee(int employeeId) {
        for (Employee employee : employees) {
            if (employee.getEmployeeId() == employeeId) {
                return employee;
            }
        }
        return null;
    }
    public boolean updateEmployee(Employee updatedEmployee) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmployeeId() == updatedEmployee.getEmployeeId()) {
                employees.set(i, updatedEmployee);
                return true;
            }
        }
        return false;
    }
    public boolean removeEmployee(int employeeId) {
        Employee employee = findEmployee(employeeId);
        if (employee != null) {
            employees.remove(employee);
            return true;
        }
        return false;
    }
    public void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee employee : employees) {
            System.out.println("ID: " + employee.getEmployeeId());
            System.out.println("Name: " + employee.getName());
            System.out.println("Basic Salary: " + employee.getBasicSalary());
            System.out.println("-------------------------");
        }
    }
}