import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class FileManager {
    private static final String FILE_NAME = "data/employees.txt";
    public void saveEmployee(Employee employee) {
        List<Employee> employees = readAllEmployees();
        if (findEmployee(employee.getEmployeeId()) != null) {
            System.out.println("Employee ID already exists!");
            return;
        }
        employees.add(employee);
        writeAllEmployees(employees);
    }
    public List<Employee> readAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return employees;
        }
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] data = scanner.nextLine().split(",", -1);
                if (data.length == 5) {
                    try {
                        employees.add(new Employee(
                            Integer.parseInt(data[0]),
                            data[1],
                            Double.parseDouble(data[2]),
                            Integer.parseInt(data[3]),
                            Integer.parseInt(data[4])
                        ));
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid record.");
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return employees;
    }
    public Employee findEmployee(int employeeId) {
        for (Employee employee : readAllEmployees()) {
            if (employee.getEmployeeId() == employeeId) {
                return employee;
            }
        }
        return null;
    }
    private void writeAllEmployees(List<Employee> employees) {
        File folder = new File("data");
        if (!folder.exists()) {
            folder.mkdirs();
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Employee employee : employees) {
                writer.println(
                    employee.getEmployeeId() + "," +
                    employee.getName() + "," +
                    employee.getBasicSalary() + "," +
                    employee.getWorkingDays() + "," +
                    employee.getPresentDays()
                );
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
    public boolean updateEmployee(Employee updatedEmployee) {
        List<Employee> employees = readAllEmployees();
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmployeeId() == updatedEmployee.getEmployeeId()) {
                employees.set(i, updatedEmployee);
                writeAllEmployees(employees);
                return true;
            }
        }
        return false;
    }
    public boolean deleteEmployee(int employeeId) {
        List<Employee> employees = readAllEmployees();
        boolean removed = employees.removeIf(employee -> employee.getEmployeeId() == employeeId);
        if (removed) {
            writeAllEmployees(employees);
        }
        return removed;
    }
    public String getSavedEmployees() {
        List<Employee> employees = readAllEmployees();
        if (employees.isEmpty()) {
            return "No saved employee records found.";
        }
        StringBuilder result = new StringBuilder();
        result.append("========== SAVED EMPLOYEES ==========\n\n");
        for (Employee employee : employees) {
            result.append("Employee ID  : ").append(employee.getEmployeeId()).append("\n");
            result.append("Name         : ").append(employee.getName()).append("\n");
            result.append("Basic Salary : Rs. ").append(employee.getBasicSalary()).append("\n");
            result.append("Working Days : ").append(employee.getWorkingDays()).append("\n");
            result.append("Present Days : ").append(employee.getPresentDays()).append("\n");
            result.append("------------------------------------\n");
        }
        return result.toString();
    }
    public void displaySavedEmployees() {
        System.out.println(getSavedEmployees());
    }
}