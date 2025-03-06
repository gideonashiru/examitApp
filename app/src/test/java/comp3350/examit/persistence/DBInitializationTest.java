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
//    @Test
//    public void testTablesExistence() {
//        try (Connection conn = getConnection()) {
//            DatabaseMetaData metaData = conn.getMetaData();
//            // HSQLDB typically converts unquoted table names to uppercase.
//            ResultSet rs = metaData.getTables(null, null, "%", new String[]{"TABLE"});
//            StringBuilder tableNames = new StringBuilder();
//            boolean hasUsers = false;
//            boolean hasStudyMaterial = false;
//            boolean hasStudyGuides = false;
//            while (rs.next()) {
//                String tableName = rs.getString("TABLE_NAME");
//                tableNames.append(tableName).append("\n");
//                if (tableName.equalsIgnoreCase("users")) {
//                    hasUsers = true;
//                }
//                if (tableName.equalsIgnoreCase("studymaterial")) {
//                    hasStudyMaterial = true;
//                }
//                if (tableName.equalsIgnoreCase("studyguides")) {
//                    hasStudyGuides = true;
//                }
//            }
//            rs.close();
//            System.out.println("Tables in database:\n" + tableNames.toString());
//
//            // Assert that the expected tables exist.
//            assertTrue("The 'users' table should exist", hasUsers);
//            assertTrue("The 'studymaterial' table should exist", hasStudyMaterial);
//            assertTrue("The 'studyguides' table should exist", hasStudyGuides);
//        } catch (Exception e) {
//            e.printStackTrace();
//            fail("Exception occurred: " + e.getMessage());
//        }
//    }
}

