package comp3350.examit.persistence;

import org.junit.Test;
import static org.junit.Assert.*;

import java.sql.*;

public class DBInitializationTest {
    // Adjust this path according to your configuration.
    private final String dbPath = "db/ExamIt";

    // Helper method to obtain a connection.
    private Connection getConnection() throws ClassNotFoundException, SQLException {
        // Load the HSQLDB JDBC driver
        Class.forName("org.hsqldb.jdbc.JDBCDriver");
        // Build and return the connection
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    @Test
    public void testConnection() {
        try {
            Connection conn = getConnection();
            // Assert that the connection is not null.
            assertNotNull("Connection should not be null", conn);
            System.out.println("DB connection successful!");
            conn.close();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            fail("HSQLDB driver not found: " + e.getMessage());
        } catch (SQLException e) {
            e.printStackTrace();
            fail("Failed to connect to DB: " + e.getMessage());
        }
    }

}

