import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeManager manager = new EmployeeManager();
        PayrollCalculator calculator = new PayrollCalculator();
        FileManager fileManager = new FileManager();
        int choice;
        do {
            System.out.println("\n===== EMPLOYEE PAYROLL SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Calculate Salary");
            System.out.println("4. Save Employee");
            System.out.println("5. View Saved Employees");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Basic Salary: ");
                    double salary = sc.nextDouble();
                    System.out.print("Enter Working Days: ");
                    int workingDays = sc.nextInt();
                    System.out.print("Enter Present Days: ");
                    int presentDays = sc.nextInt();
                    Employee employee = new Employee(
                        id, name, salary, workingDays, presentDays
                    );
                    manager.addEmployee(employee);
                    break;
                case 2:
                    manager.displayEmployees();
                    break;
                case 3:
                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();
                    Employee found = manager.findEmployee(searchId);
                    if (found != null) {
                        double netSalary =
                            calculator.calculateNetSalary(found);
                        System.out.println("Employee Name: "
                            + found.getName());
                        System.out.println("Net Salary: Rs. "
                            + netSalary);
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;
                case 4:
                    System.out.print("Enter Employee ID to save: ");
                    int saveId = sc.nextInt();
                    Employee saveEmployee =
                        manager.findEmployee(saveId);
                    if (saveEmployee != null) {
                        fileManager.saveEmployee(saveEmployee);
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;
                case 5:
                    fileManager.displaySavedEmployees();
                    break;
                case 0:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
        sc.close();
    }
}
