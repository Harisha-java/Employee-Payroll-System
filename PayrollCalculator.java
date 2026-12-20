import java.text.DecimalFormat;
public class PayrollCalculator {
    public double calculateGrossSalary(Employee employee) {
        double dailySalary = employee.getBasicSalary() / employee.getWorkingDays();
        return dailySalary * employee.getPresentDays();
    }
    public double calculatePF(double grossSalary) {
        return grossSalary * 0.12;
    }
    public double calculateTax(double grossSalary) {
        if (grossSalary <= 25000) {
            return 0;
        } else if (grossSalary <= 50000) {
            return grossSalary * 0.05;
        } else {
            return grossSalary * 0.10;
        }
    }
    public double calculateNetSalary(Employee employee) {
        double grossSalary = calculateGrossSalary(employee);
        double pf = calculatePF(grossSalary);
        double tax = calculateTax(grossSalary);
        return grossSalary - pf - tax;
    }
    public String generatePayslip(Employee employee) {
        double grossSalary = calculateGrossSalary(employee);
        double pf = calculatePF(grossSalary);
        double tax = calculateTax(grossSalary);
        double netSalary = grossSalary - pf - tax;
        DecimalFormat df = new DecimalFormat("#,##0.00");
        return "========================================\n" +
               "             EMPLOYEE PAYSLIP           \n" +
               "========================================\n\n" +
               "Employee ID       : " + employee.getEmployeeId() + "\n" +
               "Name              : " + employee.getName() + "\n" +
               "Basic Salary      : Rs. " + df.format(employee.getBasicSalary()) + "\n" +
               "Working Days      : " + employee.getWorkingDays() + "\n" +
               "Present Days      : " + employee.getPresentDays() + "\n" +
               "Gross Salary      : Rs. " + df.format(grossSalary) + "\n" +
               "PF Deduction      : Rs. " + df.format(pf) + "\n" +
               "Tax Deduction     : Rs. " + df.format(tax) + "\n" +
               "----------------------------------------\n" +
               "NET SALARY        : Rs. " + df.format(netSalary) + "\n" +
               "========================================";
    }
}