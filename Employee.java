public class Employee {
    private int employeeId;
    private String name;
    private double basicSalary;
    private int workingDays;
    private int presentDays;
    public Employee(int employeeId, String name, double basicSalary, int workingDays, int presentDays) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
        this.workingDays = workingDays;
        this.presentDays = presentDays;
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public String getName() {
        return name;
    }
    public double getBasicSalary() {
        return basicSalary;
    }
    public int getWorkingDays() {
        return workingDays;
    }
    public int getPresentDays() {
        return presentDays;
    }
}