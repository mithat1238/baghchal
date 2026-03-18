package be.kdg.baghchal.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class that manages the PostgreSQL JDBC connection.
 * Uses a singleton pattern so only one connection is kept open.
 */
public class DatabaseConnection {

    // ── Change these three constants to match your PostgreSQL setup ──────────
    private static final String URL      = "jdbc:postgresql://localhost:5432/bagchal";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "Student_1234";
    // ─────────────────────────────────────────────────────────────────────────

    private static Connection connection = null;

    /** Returns (and lazily creates) the shared Connection. */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Step 1 – Load the driver (optional since JDBC 4, but explicit is fine)
                try {
                    Class.forName("org.postgresql.Driver");
                } catch (ClassNotFoundException e) {
                    System.err.println("Fatal error: cannot load PostgreSQL driver");
                    System.exit(1);
                }

                // Step 2 – Make a connection
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("Database connected successfully.");
            }
        } catch (SQLException e) {
            System.err.println("Connection to DB failed: " + e.getMessage());
        }
        return connection;
    }

    /** Closes the shared connection (call on application shutdown). */
    public static void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}