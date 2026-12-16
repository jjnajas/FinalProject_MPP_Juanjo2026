
package edu.miu.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            System.getProperty("test.db") != null
                    ? "jdbc:sqlite:soccer_training_test.db"
                    : "jdbc:sqlite:soccer_training.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        String sql = """
                CREATE TABLE IF NOT EXISTS training_sessions (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    date TEXT NOT NULL,
                    exercise_name TEXT NOT NULL,
                    duration INTEGER NOT NULL,
                    intensity TEXT NOT NULL,
                    notes TEXT
                )
                """;

        try (Connection connection = getConnection();
             var statement = connection.createStatement()) {
            statement.execute(sql);
            System.out.println("Database initialized successfully!");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
