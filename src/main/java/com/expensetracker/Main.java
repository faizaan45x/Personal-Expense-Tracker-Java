package com.expensetracker;

import com.expensetracker.database.DatabaseConnection;
import com.expensetracker.gui.MainFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );

            // Check the database connection before opening the GUI.
            try (var connection = DatabaseConnection.getConnection()) {
                System.out.println("Database connected successfully!");
            }

            SwingUtilities.invokeLater(() -> {
                MainFrame frame = new MainFrame();
                frame.setVisible(true);
            });

        } catch (Exception e) {
            System.err.println("Application startup failed: "
                + e.getMessage());
            javax.swing.JOptionPane.showMessageDialog(
                null,
                "Could not connect to MySQL.\n"
                + "Start MySQL in XAMPP and import expense_tracker.sql.\n\n"
                + e.getMessage(),
                "Startup Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }
}