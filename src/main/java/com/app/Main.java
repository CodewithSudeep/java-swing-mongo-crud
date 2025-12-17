package com.app;

import com.app.ui.StudentManagementUI;

import javax.swing.*;

/**
 * Main entry point for the Student Management System
 */
public class Main {
    public static void main(String[] args) {
        // Set system look and feel for better appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Failed to set look and feel: " + e.getMessage());
        }

        // Create and display the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                StudentManagementUI ui = new StudentManagementUI();
                ui.setVisible(true);
            } catch (Exception e) {
                System.err.println("Failed to start application: " + e.getMessage());
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Failed to connect to MongoDB.\n" +
                        "Please ensure MongoDB is running on localhost:27017\n\n" +
                        "Error: " + e.getMessage(),
                        "Connection Error",
                        JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}

