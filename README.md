# Employee Payroll Management System

## Internship Details
- **Intern Name:** Harisha A
- **Intern ID:** CIS721
- **Internship Duration:** 4 Weeks
- **Project Name:** Employee Payroll Management System
- **Domain:** Java Programming

## Project Description
The Employee Payroll Management System is a Java-based desktop application developed using Java Swing. It helps manage employee details, calculate salaries, maintain employee records, and generate payslips.

## Project Scope
The main objective of this project is to simplify employee payroll management through a user-friendly graphical interface.

### Features
- Add new employee details
- Search employee records
- Update employee information
- Delete employee records
- Calculate gross salary
- Calculate Provident Fund (PF) deductions
- Calculate tax deductions
- Calculate net salary
- Generate employee payslips
- Save and retrieve employee records using file handling

## Technologies Used
- Java
- Java Swing
- Java AWT
- File Handling
- VS Code IDE

## Project Structure
```text
Employee-Payroll-System/
├── src/
│   ├── Employee.java
│   ├── EmployeeManager.java
│   ├── PayrollCalculator.java
│   ├── FileManager.java
│   ├── Main.java
│   └── PayrollGUI.java
├── data/
│   └── employees.txt
├── screenshots/
└── README.md
```

## How to Run the Project

1. Install Java JDK.
2. Open the project in VS Code.
3. Compile the Java source files:

```bash
javac -d out src/*.java
```

4. Run the application:

```bash
java -cp out PayrollGUI
```

## Salary Calculation
- Gross Salary = Basic Salary / Working Days × Present Days
- PF Deduction = 12% of Gross Salary
- Tax Deduction is calculated based on predefined salary slabs.
- Net Salary = Gross Salary − PF − Tax

*Note: Tax and PF calculations are simplified for this academic project.*

## Conclusion
The Employee Payroll Management System provides a simple way to manage employee information and perform basic payroll calculations. This project helped develop practical knowledge of Java programming, GUI development, object-oriented programming, and file handling.
