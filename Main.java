import database.DatabaseManager;
import gui.InventoryGUI;

import javax.swing.*;

/**
 * Main entry point for the Inventory Management System.
 * Initializes the SQLite database and launches the GUI.
 */
public class Main {

    public static void main(String[] args) {

        // Initialize SQLite database and table
        try {
            DatabaseManager.initializeDatabase();
            System.out.println(
                    "Database initialized successfully.");
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Failed to initialize database.\n\n"
                    + "Error: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // Launch GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new InventoryGUI());
    }
}