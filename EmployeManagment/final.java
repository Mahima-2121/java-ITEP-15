import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

 class EmployeeManagementSystem extends JFrame {
    private JTextField tfId, tfName, tfAge, tfDept, tfSalary, tfDeleteId;
    private DefaultTableModel tableModel;
    private JTable table;
    private File dataFile = new File("employees.txt"); // file to save data

    public EmployeeManagementSystem() {
        super("Employee Management System");
        initComponents();
        loadFromFile(); // load existing employees when program starts
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        formPanel.add(new JLabel("ID:"));
        tfId = new JTextField();
        formPanel.add(tfId);

        formPanel.add(new JLabel("Name:"));
        tfName = new JTextField();
        formPanel.add(tfName);

        formPanel.add(new JLabel("Age:"));
        tfAge = new JTextField();
        formPanel.add(tfAge);

        formPanel.add(new JLabel("Department:"));
        tfDept = new JTextField();
        formPanel.add(tfDept);

        formPanel.add(new JLabel("Salary:"));
        tfSalary = new JTextField();
        formPanel.add(tfSalary);

        // Table
        tableModel = new DefaultTableModel(new Object[]{"ID", "Name", "Age", "Dept", "Salary"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Buttons
        JButton addBtn = new JButton("Add Employee");
        JButton saveBtn = new JButton("Save to File");

        // Delete section
        JPanel deletePanel = new JPanel();
        deletePanel.add(new JLabel("Enter ID to Delete:"));
        tfDeleteId = new JTextField(10);
        deletePanel.add(tfDeleteId);
        JButton deleteBtn = new JButton("Delete by ID");
        deletePanel.add(deleteBtn);

        // Add actions
        addBtn.addActionListener(e -> addEmployee());
        saveBtn.addActionListener(e -> saveToFile());
        deleteBtn.addActionListener(e -> deleteById());

        // Frame layout
        setLayout(new BorderLayout(10, 10));
        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(addBtn);
        bottomPanel.add(saveBtn);
        add(bottomPanel, BorderLayout.SOUTH);
        add(deletePanel, BorderLayout.EAST);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 400);
        setLocationRelativeTo(null);
    }

    // Add employee to table
    private void addEmployee() {
        String id = tfId.getText().trim();
        String name = tfName.getText().trim();
        String age = tfAge.getText().trim();
        String dept = tfDept.getText().trim();
        String salary = tfSalary.getText().trim();

        if (id.isEmpty() || name.isEmpty() || age.isEmpty() || dept.isEmpty() || salary.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        tableModel.addRow(new Object[]{id, name, age, dept, salary});
        clearFields();
    }

    // Clear input fields
    private void clearFields() {
        tfId.setText("");
        tfName.setText("");
        tfAge.setText("");
        tfDept.setText("");
        tfSalary.setText("");
    }

    // Delete employee by ID
    private void deleteById() {
        String deleteId = tfDeleteId.getText().trim();
        if (deleteId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter an ID to delete.");
            return;
        }

        boolean found = false;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (tableModel.getValueAt(i, 0).toString().equals(deleteId)) {
                tableModel.removeRow(i);
                found = true;
                break;
            }
        }

        if (found) {
            JOptionPane.showMessageDialog(this, "Employee with ID " + deleteId + " deleted.");
            saveToFile(); // update file
        } else {
            JOptionPane.showMessageDialog(this, "ID not found!");
        }
    }

    // Save table data to file
    private void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(dataFile))) {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String row = tableModel.getValueAt(i, 0) + "," +
                             tableModel.getValueAt(i, 1) + "," +
                             tableModel.getValueAt(i, 2) + "," +
                             tableModel.getValueAt(i, 3) + "," +
                             tableModel.getValueAt(i, 4);
                bw.write(row);
                bw.newLine();
            }
            JOptionPane.showMessageDialog(this, "Data saved successfully.");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    // Load data from file into table
    private void loadFromFile() {
        if (!dataFile.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(dataFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                tableModel.addRow(data);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmployeeManagementSystem().setVisible(true));
    }
}