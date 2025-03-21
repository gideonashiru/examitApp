package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.MockQuestion;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.persistence.MocktestPersistence;

public class MocktestPersistenceHSQLDB implements MocktestPersistence {
    List<Mocktest> mocktestList;
    private final String dbPath;

    public MocktestPersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    @Override
    public Mocktest getMocktestById(String materialId) {
        Mocktest test = null;
        String sql = "SELECT mt.testId, mt.testName, mt.testResult, sm.owner " +
                "FROM mockTests mt " +
                "JOIN studyMaterial sm ON mt.testId = sm.materialId " +
                "WHERE mt.testId = ? AND sm.materialType = 3"; // assuming 3 indicates a mock test
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, materialId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String testName = rs.getString("testName");
                    double testResult = rs.getDouble("testResult");
                    String owner = rs.getString("owner");
                    // Construct a new Mocktest. Adjust constructor as needed.
                    test = new Mocktest(materialId, owner, 3, testName, testResult);
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving Mocktest by materialId: " + materialId, e);
        }
        return test;
    }

    @Override
    public List<Mocktest> getMocktestList() {
        List<Mocktest> mocktestList = new ArrayList<>();
        String query = "SELECT mts.testId, mts.testName, mts.testResult, sm.owner " +
                "FROM mockTests mts " +
                "JOIN studyMaterial sm ON mts.testId = sm.materialId";
        try (Connection conn = connection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                String testId = rs.getString("testId"); // Use getString for VARCHAR testId.
                String testName = rs.getString("testName");
                double testResult = rs.getDouble("testResult");
                String owner = rs.getString("owner");
                // Construct a new Mocktest.
                // You may adjust this constructor as needed.
                Mocktest test = new Mocktest(testId, owner, 3, testName, testResult);
                mocktestList.add(test);
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving mock test list", e);
        }
        return Collections.unmodifiableList(mocktestList);
    }

    @Override
    public void insertMockTest(Mocktest test) {
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);
            // Step 1: Insert into studyMaterial table with materialType = 3 for mock tests.
            String sqlStudy = "INSERT INTO studyMaterial (materialId, owner, title, materialType) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstStudy = conn.prepareStatement(sqlStudy)) {
                // In this design, you should provide a testId (e.g., a UUID) in test.getID()
                pstStudy.setString(1, test.getID());
                pstStudy.setString(2, test.getOwner());
                pstStudy.setString(3, test.getTestName());
                pstStudy.setInt(4, 3); // 3 indicates a mock test.
                int affected = pstStudy.executeUpdate();
                if (affected == 0) {
                    conn.rollback();
                    throw new PersistenceException("Failed to insert study material for mock test", null);
                }
            }

            // Step 2: Insert into mockTests table.
            String query = "INSERT INTO mockTests (testId, testName, testResult) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, test.getID());
                stmt.setString(2, test.getTestName());
                stmt.setDouble(3, test.getTestResult());
                if (stmt.executeUpdate() == 0) {
                    conn.rollback();
                    throw new PersistenceException("Failed to insert mock test details", null);
                }
            }
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    throw new PersistenceException("Error rolling back transaction", ex);
                }
            }
            throw new PersistenceException("Error inserting mock test", e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    throw new PersistenceException("Error closing connection", e);
                }
            }
        }
    }

    @Override
    public void insertTestQuestion(MockQuestion q, Mocktest test) {
        // Get the test ID (as a String) from the mockTests table.
        String testId = null;
        String query = "SELECT testId FROM mockTests WHERE testName = ?";
        try (Connection connection = connection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, test.getTestName());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    testId = rs.getString("testId");
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving test ID for test: " + test.getTestName(), e);
        }

        if (testId == null) {
            throw new PersistenceException("Test ID not found for test: " + test.getTestName(), null);
        }

        query = "INSERT INTO mockQuestions (testId, question, answer, userAnswer) VALUES (?, ?, ?, ?)";
        try (Connection connection = connection();
             PreparedStatement stmt = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, testId);
            stmt.setString(2, q.getQuestion());
            stmt.setString(3, q.getAnswer());
            stmt.setString(4, q.getUserAnswer());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenceException("Error inserting test question for test ID: " + testId, e);
        }
    }

    @Override
    public void insertFlashcardToTest(FlashCard f, Mocktest test) {
        MockQuestion mockQuestion = new MockQuestion(f.getQuestion(), f.getAnswer(), null);
        insertTestQuestion(mockQuestion, test);
    }

    @Override
    public boolean isTestNameValid(String name) {
        List<String> testNames = new ArrayList<>();
        String query = "SELECT testName FROM mockTests";
        try (Connection connection = connection();
             PreparedStatement stmt = connection.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                testNames.add(rs.getString("testName"));
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error checking test names", e);
        }
        boolean result = true;
        int index = 0;
        while (index < testNames.size()) {
            if (testNames.get(index).equals(name)) {
                result = false;
                break;
            }
            index++;
        }
        return result;
    }
}
