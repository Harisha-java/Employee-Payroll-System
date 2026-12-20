import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
public class PayrollGUI extends JFrame {
    private JTextField idField, nameField, salaryField;
    private JTextField workingDaysField, presentDaysField;
    private JTextArea outputArea;
    private EmployeeManager manager;
    private PayrollCalculator calculator;
    private FileManager fileManager;
    private final Color navy = new Color(20, 45, 100);
    private final Color blue = new Color(35, 100, 190);
    private final Color background = new Color(240, 244, 250);
    public PayrollGUI() {
        manager = new EmployeeManager();
        calculator = new PayrollCalculator();
        fileManager = new FileManager();
        setTitle("Employee Payroll Management System");
        setSize(1000, 750);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(background);
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(new EmptyBorder(25, 35, 25, 35));
        JLabel title = new JLabel("EMPLOYEE PAYROLL SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        JLabel subtitle = new JLabel("Manage Employees | Calculate Salary | Generate Payslip");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(Color.WHITE);
        JPanel heading = new JPanel(new GridLayout(2, 1, 5, 5));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);
        header.add(heading, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);
        JPanel page = new JPanel();
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));
        page.setBackground(background);
        page.setBorder(new EmptyBorder(25, 30, 30, 30));
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(210, 220, 235), 1),
            new EmptyBorder(25, 30, 25, 30)
        ));
        formPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 550));
        formPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JLabel formTitle = new JLabel("Employee Details");
        formTitle.setFont(new Font("Arial", Font.BOLD, 21));
        formTitle.setForeground(navy);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        formPanel.add(formTitle, gbc);
        gbc.gridwidth = 1;
        idField = new JTextField(20);
        nameField = new JTextField(20);
        salaryField = new JTextField(20);
        workingDaysField = new JTextField(20);
        presentDaysField = new JTextField(20);
        addFormRow(formPanel, gbc, "Employee ID:", idField, 1);
        addFormRow(formPanel, gbc, "Employee Name:", nameField, 2);
        addFormRow(formPanel, gbc, "Basic Salary (Rs.):", salaryField, 3);
        addFormRow(formPanel, gbc, "Working Days:", workingDaysField, 4);
        addFormRow(formPanel, gbc, "Present Days:", presentDaysField, 5);
        JButton addButton = createButton("Add Employee", blue);
        JButton searchButton = createButton("Search Employee", new Color(100, 90, 180));
        JButton calculateButton = createButton("Calculate Salary", navy);
        JButton updateButton = createButton("Update Employee", new Color(230, 145, 40));
        JButton saveButton = createButton("Save Employee", new Color(20, 145, 125));
        JButton deleteButton = createButton("Delete Employee", new Color(190, 55, 65));
        JButton viewButton = createButton("View Saved Employees", new Color(120, 85, 180));
        JButton clearButton = createButton("Clear", new Color(110, 125, 150));
        addButtonRow(formPanel, gbc, addButton, searchButton, 6);
        addButtonRow(formPanel, gbc, calculateButton, updateButton, 7);
        addButtonRow(formPanel, gbc, saveButton, deleteButton, 8);
        addButtonRow(formPanel, gbc, viewButton, clearButton, 9);
        JPanel outputPanel = new JPanel(new BorderLayout(10, 15));
        outputPanel.setBackground(Color.WHITE);
        outputPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(210, 220, 235), 1),
            new EmptyBorder(20, 25, 20, 25)
        ));
        outputPanel.setPreferredSize(new Dimension(900, 480));
        outputPanel.setMinimumSize(new Dimension(700, 480));
        outputPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 480));
        outputPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel outputTitle = new JLabel("PAYSLIP / OUTPUT");
        outputTitle.setFont(new Font("Arial", Font.BOLD, 22));
        outputTitle.setForeground(navy);
        outputArea = new JTextArea(15, 60);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 17));
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setBackground(new Color(248, 250, 255));
        outputArea.setMargin(new Insets(20, 20, 20, 20));
        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setBorder(new LineBorder(new Color(190, 205, 225), 1));
        outputPanel.add(outputTitle, BorderLayout.NORTH);
        outputPanel.add(outputScroll, BorderLayout.CENTER);
        page.add(formPanel);
        page.add(Box.createVerticalStrut(25));
        page.add(outputPanel);
        JScrollPane mainScrollPane = new JScrollPane(page);
        mainScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        mainScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        mainScrollPane.getVerticalScrollBar().setUnitIncrement(25);
        add(mainScrollPane, BorderLayout.CENTER);
        addButton.addActionListener(e -> addEmployee());
        searchButton.addActionListener(e -> searchEmployee());
        calculateButton.addActionListener(e -> calculateSalary());
        updateButton.addActionListener(e -> updateEmployee());
        saveButton.addActionListener(e -> saveEmployee());
        deleteButton.addActionListener(e -> deleteEmployee());
        viewButton.addActionListener(e -> viewSavedEmployees());
        clearButton.addActionListener(e -> clearFields());
        setVisible(true);
    }
    private void addFormRow(JPanel panel, GridBagConstraints gbc, String label, JTextField field, int row) {
    JLabel text = new JLabel(label);
    text.setFont(new Font("Arial", Font.BOLD, 15));
    field.setFont(new Font("Arial", Font.PLAIN, 18));
    field.setPreferredSize(new Dimension(300, 38));
    field.setMinimumSize(new Dimension(300, 38));
    gbc.gridy = row;
    gbc.gridx = 0;
    gbc.weightx = 0;
    panel.add(text, gbc);
    gbc.gridx = 1;
    gbc.weightx = 0;
    panel.add(field, gbc);
    gbc.weightx = 0;
}
    private void addButtonRow(JPanel panel, GridBagConstraints gbc, JButton first, JButton second, int row) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        panel.add(first, gbc);
        gbc.gridx = 1;
        panel.add(second, gbc);
    }
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color buttonColor = getModel().isPressed() ? color.darker() : color;
                g2.setColor(buttonColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 22, 22);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(220, 42));
        button.setBorder(new EmptyBorder(8, 12, 8, 12));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    private Employee createEmployee() {
        int id = Integer.parseInt(idField.getText().trim());
        String name = nameField.getText().trim();
        double salary = Double.parseDouble(salaryField.getText().trim());
        int workingDays = Integer.parseInt(workingDaysField.getText().trim());
        int presentDays = Integer.parseInt(presentDaysField.getText().trim());
        if (id <= 0 || name.isEmpty() || salary <= 0 || workingDays <= 0 || presentDays < 0 || presentDays > workingDays || name.contains(",")) {
            throw new IllegalArgumentException("Invalid employee details.");
        }
        return new Employee(id, name, salary, workingDays, presentDays);
    }
    private void addEmployee() {
        try {
            Employee employee = createEmployee();
            if (fileManager.findEmployee(employee.getEmployeeId()) != null || manager.findEmployee(employee.getEmployeeId()) != null) {
                showMessage("Employee ID already exists!");
                return;
            }
            manager.addEmployee(employee);
            outputArea.setText("EMPLOYEE ADDED SUCCESSFULLY!\n\nEmployee ID: " + employee.getEmployeeId() + "\nEmployee Name: " + employee.getName());
        } catch (Exception ex) {
            showMessage("Please enter valid employee details.");
        }
    }
    private void searchEmployee() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            Employee employee = fileManager.findEmployee(id);
            if (employee == null) {
                employee = manager.findEmployee(id);
            }
            if (employee == null) {
                showMessage("Employee not found!");
                return;
            }
            fillFields(employee);
            outputArea.setText("EMPLOYEE FOUND SUCCESSFULLY!\n\nEmployee ID: " + employee.getEmployeeId() + "\nEmployee Name: " + employee.getName());
        } catch (Exception ex) {
            showMessage("Enter a valid Employee ID.");
        }
    }
    private void calculateSalary() {
        try {
            Employee employee = createEmployee();
            outputArea.setText(calculator.generatePayslip(employee));
            outputArea.setCaretPosition(0);
        } catch (Exception ex) {
            showMessage("Please enter valid employee details.");
        }
    }
    private void saveEmployee() {
        try {
            Employee employee = createEmployee();
            if (fileManager.findEmployee(employee.getEmployeeId()) != null) {
                showMessage("Employee ID already exists!");
                return;
            }
            fileManager.saveEmployee(employee);
            manager.addEmployee(employee);
            outputArea.setText("EMPLOYEE RECORD SAVED SUCCESSFULLY!\n\nEmployee ID: " + employee.getEmployeeId() + "\nEmployee Name: " + employee.getName());
        } catch (Exception ex) {
            showMessage("Please enter valid employee details.");
        }
    }
    private void viewSavedEmployees() {
        outputArea.setText(fileManager.getSavedEmployees());
        outputArea.setCaretPosition(0);
    }
    private void updateEmployee() {
        try {
            Employee employee = createEmployee();
            if (!fileManager.updateEmployee(employee)) {
                showMessage("Employee not found in saved records!");
                return;
            }
            outputArea.setText("EMPLOYEE UPDATED SUCCESSFULLY!\n\nEmployee ID: " + employee.getEmployeeId());
        } catch (Exception ex) {
            showMessage("Please enter valid employee details.");
        }
    }
    private void deleteEmployee() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this employee?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (choice != JOptionPane.YES_OPTION) {
                return;
            }
            if (fileManager.deleteEmployee(id)) {
                manager.removeEmployee(id);
                outputArea.setText("EMPLOYEE DELETED SUCCESSFULLY!\n\nEmployee ID: " + id);
            } else {
                showMessage("Employee not found!");
            }
        } catch (Exception ex) {
            showMessage("Enter a valid Employee ID.");
        }
    }
    private void fillFields(Employee employee) {
        idField.setText(String.valueOf(employee.getEmployeeId()));
        nameField.setText(employee.getName());
        salaryField.setText(String.valueOf(employee.getBasicSalary()));
        workingDaysField.setText(String.valueOf(employee.getWorkingDays()));
        presentDaysField.setText(String.valueOf(employee.getPresentDays()));
    }
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        salaryField.setText("");
        workingDaysField.setText("");
        presentDaysField.setText("");
        outputArea.setText("");
    }
    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Employee Payroll System", JOptionPane.INFORMATION_MESSAGE);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PayrollGUI());
    }
}