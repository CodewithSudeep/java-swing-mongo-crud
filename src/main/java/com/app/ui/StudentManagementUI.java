package com.app.ui;

import com.app.dao.StudentDAO;
import com.app.model.Student;
import org.bson.types.ObjectId;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Main GUI class for Student Management System
 * Provides a modern interface for CRUD operations
 */
public class StudentManagementUI extends JFrame {
    private final StudentDAO studentDAO;
    
    // UI Components
    private JTextField nameField, emailField, ageField, courseField, searchField;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JButton addButton, updateButton, deleteButton, clearButton, searchButton, refreshButton;
    private Student selectedStudent;

    public StudentManagementUI() {
        this.studentDAO = new StudentDAO();
        initializeUI();
        loadStudents();
    }

    /**
     * Initialize the user interface
     */
    private void initializeUI() {
        setTitle("Student Management System - MongoDB");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(240, 240, 245));

        // Header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form Panel (Left)
        JPanel formPanel = createFormPanel();
        mainPanel.add(formPanel, BorderLayout.WEST);

        // Table Panel (Center)
        JPanel tablePanel = createTablePanel();
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(mainPanel);
    }

    /**
     * Create header panel with title and statistics
     */
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(63, 81, 181));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("Student Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Manage student records with MongoDB");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(200, 200, 255));

        JPanel titleContainer = new JPanel(new GridLayout(2, 1));
        titleContainer.setBackground(new Color(63, 81, 181));
        titleContainer.add(titleLabel);
        titleContainer.add(subtitleLabel);

        headerPanel.add(titleContainer, BorderLayout.WEST);

        return headerPanel;
    }

    /**
     * Create form panel for student input
     */
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        formPanel.setPreferredSize(new Dimension(350, 0));

        // Form Title
        JLabel formTitle = new JLabel("Student Details");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        formTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(formTitle);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Form Fields
        nameField = addFormField(formPanel, "Name:");
        emailField = addFormField(formPanel, "Email:");
        ageField = addFormField(formPanel, "Age:");
        courseField = addFormField(formPanel, "Course:");

        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setMaximumSize(new Dimension(310, 90));

        addButton = createStyledButton("Add", new Color(76, 175, 80));
        updateButton = createStyledButton("Update", new Color(33, 150, 243));
        deleteButton = createStyledButton("Delete", new Color(244, 67, 54));
        clearButton = createStyledButton("Clear", new Color(158, 158, 158));

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        formPanel.add(buttonPanel);

        // Add button listeners
        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        clearButton.addActionListener(e -> clearForm());

        return formPanel;
    }

    /**
     * Add a form field with label
     */
    private JTextField addFormField(JPanel panel, String labelText) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField textField = new JTextField();
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        panel.add(label);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(textField);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        return textField;
    }

    /**
     * Create styled button
     */
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }

    /**
     * Create table panel for displaying students
     */
    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel("Search by Name:");
        searchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        searchButton = createStyledButton("Search", new Color(255, 152, 0));
        searchButton.setPreferredSize(new Dimension(90, 30));
        
        refreshButton = createStyledButton("Refresh", new Color(96, 125, 139));
        refreshButton.setPreferredSize(new Dimension(90, 30));

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        // Add listeners
        searchButton.addActionListener(e -> searchStudents());
        refreshButton.addActionListener(e -> loadStudents());

        // Table
        String[] columnNames = {"ID", "Name", "Email", "Age", "Course"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        studentTable.setRowHeight(30);
        studentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        studentTable.getTableHeader().setBackground(new Color(63, 81, 181));
        // studentTable.getTableHeader().setForeground(Color.WHITE);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.setGridColor(new Color(230, 230, 230));

        // Table selection listener
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = studentTable.getSelectedRow();
                if (selectedRow != -1) {
                    populateFormFromTable(selectedRow);
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }

    /**
     * Load all students into table
     */
    private void loadStudents() {
        tableModel.setRowCount(0);
        List<Student> students = studentDAO.getAllStudents();
        
        for (Student student : students) {
            Object[] row = {
                student.getId().toString(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getCourse()
            };
            tableModel.addRow(row);
        }
        
        clearForm();
    }

    /**
     * Search students by name
     */
    private void searchStudents() {
        String searchText = searchField.getText().trim();
        
        if (searchText.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a search term", 
                "Input Required", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        tableModel.setRowCount(0);
        List<Student> students = studentDAO.searchStudentsByName(searchText);
        
        for (Student student : students) {
            Object[] row = {
                student.getId().toString(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getCourse()
            };
            tableModel.addRow(row);
        }

        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No students found matching: " + searchText, 
                "No Results", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Add a new student
     */
    private void addStudent() {
        if (!validateForm()) {
            return;
        }

        try {
            Student student = new Student(
                nameField.getText().trim(),
                emailField.getText().trim(),
                Integer.parseInt(ageField.getText().trim()),
                courseField.getText().trim()
            );

            if (studentDAO.createStudent(student)) {
                JOptionPane.showMessageDialog(this, 
                    "Student added successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                loadStudents();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to add student", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Update selected student
     */
    private void updateStudent() {
        if (selectedStudent == null) {
            JOptionPane.showMessageDialog(this, 
                "Please select a student to update", 
                "No Selection", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!validateForm()) {
            return;
        }

        try {
            selectedStudent.setName(nameField.getText().trim());
            selectedStudent.setEmail(emailField.getText().trim());
            selectedStudent.setAge(Integer.parseInt(ageField.getText().trim()));
            selectedStudent.setCourse(courseField.getText().trim());

            if (studentDAO.updateStudent(selectedStudent)) {
                JOptionPane.showMessageDialog(this, 
                    "Student updated successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                loadStudents();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to update student", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Delete selected student
     */
    private void deleteStudent() {
        if (selectedStudent == null) {
            JOptionPane.showMessageDialog(this, 
                "Please select a student to delete", 
                "No Selection", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete " + selectedStudent.getName() + "?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            if (studentDAO.deleteStudent(selectedStudent.getId())) {
                JOptionPane.showMessageDialog(this, 
                    "Student deleted successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                loadStudents();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to delete student", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Populate form fields from selected table row
     */
    private void populateFormFromTable(int row) {
        String idString = tableModel.getValueAt(row, 0).toString();
        selectedStudent = studentDAO.getStudentById(new ObjectId(idString));
        
        if (selectedStudent != null) {
            nameField.setText(selectedStudent.getName());
            emailField.setText(selectedStudent.getEmail());
            ageField.setText(String.valueOf(selectedStudent.getAge()));
            courseField.setText(selectedStudent.getCourse());
        }
    }

    /**
     * Clear form fields
     */
    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        ageField.setText("");
        courseField.setText("");
        searchField.setText("");
        selectedStudent = null;
        studentTable.clearSelection();
    }

    /**
     * Validate form inputs
     */
    private boolean validateForm() {
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter student name", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            nameField.requestFocus();
            return false;
        }

        if (emailField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter email", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            emailField.requestFocus();
            return false;
        }

        try {
            int age = Integer.parseInt(ageField.getText().trim());
            if (age < 1 || age > 150) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid age (1-150)", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            ageField.requestFocus();
            return false;
        }

        if (courseField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter course name", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            courseField.requestFocus();
            return false;
        }

        return true;
    }
}

