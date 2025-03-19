package comp3350.examit.persistence.hsqldb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
    public List<Mocktest> getMocktestList() {
        // Fetch all mock tests from the database

        List<Mocktest> mocktestList = new ArrayList<>();
        String query = "SELECT mts.testId, mts.testName, mts.testResult, sm.materialId, sm.owner FROM mockTests mts " +
                "JOIN studyMaterial sm ON mts.testId = sm.materialId";

        try (Connection conn = connection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String testId = rs.getString("mts.testId");
                String testName = rs.getString("mts.testName");
                double testResult = rs.getDouble("mts.testResult");
                String owner = rs.getString("sm.owner");
                Mocktest test = new Mocktest(testId, owner, 3, testName, testResult); //creates mock test

                //now get and add its questions
                query = "SELECT * FROM mockQuestions WHERE testId = ?";

                try (Connection conn2 = connection();
                     PreparedStatement stmt2 = conn2.prepareStatement(query)) {

                    stmt2.setString(1, testId); // Set the testId parameter

                    try (ResultSet rs2 = stmt2.executeQuery()) { // Execute the query and retrieve results
                        while (rs2.next()) {
   // question VARCHAR(255) NOT NULL, answer VARCHAR(255) NOT NULL, userAnswer
                            String question = rs2.getString("question");
                            String answer = rs2.getString("answer"); // Example column
                            String userAnswer = rs2.getString("userAnswer");

                            MockQuestion mQ = new MockQuestion(question, answer,userAnswer);

                        }
                    }
                } catch (SQLException e) {

                }

                mocktestList.add(test); //add created test to List of all tests
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Collections.unmodifiableList(mocktestList);
    }


    @Override
    public void insertMockTest(Mocktest test) {
        Connection conn = null;

        try {
            conn = connection();
            conn.setAutoCommit(false);
            // Step 1: Insert into studyMaterial table with materialType = 1 (flashcard set)
            String sqlStudy = "INSERT INTO studyMaterial (owner, materialType) VALUES (?, ?)";
            PreparedStatement pstStudy = conn.prepareStatement(sqlStudy, Statement.RETURN_GENERATED_KEYS);

            pstStudy.setString(1, test.getOwner()); // Ensure mocktest has a getOwner() method.
            pstStudy.setInt(2, 1); // 1 indicates flashcard set.

            int affected = pstStudy.executeUpdate();
            if (affected == 0) {
                conn.rollback();
                return;
            }

            int generatedId = 0;
            try (ResultSet rs = pstStudy.getGeneratedKeys()) {
                if (rs.next()) {
                    generatedId = rs.getInt(1);
                } else {
                    conn.rollback();
                    return;
                }
            }

            // Step 2: Insert into mocktest table with the generated ID.
            String query = "INSERT INTO mockTests (testId, testName, testResult) VALUES (?, ?,?)";

            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1, generatedId);
            stmt.setString(2, test.getTestName());
            stmt.setDouble(3, test.getTestResult());

            if (stmt.executeUpdate() == 0) {
                conn.rollback();
                return;
            }
            conn.commit();

            // Get generated testId
//                try (ResultSet rs = stmt.getGeneratedKeys()) {
//                    if (rs.next()) {
//                        test.setTestId(rs.getInt(1));
//                    }
//                }

        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null)
                    conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    public void insertTestQuestion(MockQuestion q, Mocktest test) {
        //GET THE TEST ID FIRST
        int testId = -1;
        String query = "SELECT testId FROM mockTests WHERE testName = ?";

        try (Connection connection = connection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, test.getTestName());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    testId = rs.getInt("testId"); // Return the found testId
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        query = "INSERT INTO mockQuestions (testId, question, answer, userAnswer) VALUES (?, ?, ?, ?)";

        try (Connection connection = connection();
             PreparedStatement stmt = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, testId);
            stmt.setString(2, q.getQuestion());
            stmt.setString(3, q.getAnswer());
            stmt.setString(4, q.getUserAnswer());
            stmt.executeUpdate();

            // Get generated questionId
//            try (ResultSet rs = stmt.getGeneratedKeys()) {
//                if (rs.next()) {
//                    q.setQuestionId(rs.getInt(1));
//                }
//            }

            // Add question to test object
//            test.addTestQuestion(q);  IDK BRAHH

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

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
                testNames.add(rs.getString("testName")); // Add test name to the list
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        boolean result = true;
        int index = 0;

        while (index < testNames.size()) {
            if (testNames.get(index).equals(name)) {
                result = false;
                index = testNames.size() + 1;
            }
            index++;
        }

        return result;

    }

}
