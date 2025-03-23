package comp3350.examit.persistence.hsqldb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import comp3350.examit.application.Services;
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
        String query = "SELECT testId, testName, testResult, materialId, owner FROM mockTests mts " +
                "JOIN studyMaterial sm ON mts.materialId = sm.materialId WHERE sm.owner = ?";

        try (Connection conn = connection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {

            preparedStatement.setString(1, Services.getCurrentUser().getUserId());
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {

                String testId = rs.getString("testId");
                String materialId = rs.getString("materialId");
                String testName = rs.getString("testName");
                double testResult = rs.getDouble("testResult");
                String owner = rs.getString("owner");

                Mocktest test = new Mocktest(testId, materialId, owner, 3, testName, testResult); // creates mock test

                // now get and add its questions
                String questionQuery = "SELECT * FROM mockQuestions WHERE testId = ?";

                System.out.println("curr test own id - "+test.getTestID());

                try (PreparedStatement stmt2 = conn.prepareStatement(questionQuery)) {
                    stmt2.setString(1, testId); // Set the testId parameter

                    try (ResultSet rs2 = stmt2.executeQuery()) { // Execute the query and retrieve results
                        while (rs2.next()) {

                            int questionID = rs2.getInt("questionId");
                            String question = rs2.getString("question");
                            String answer = rs2.getString("answer"); // Example column
                            String userAnswer = rs2.getString("userAnswer");

                            MockQuestion mQ = new MockQuestion(question, answer, questionID);
                            test.addTestQuestion(mQ);
                        }
                    }
                }

                mocktestList.add(test); // add created test to List of all tests
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return mocktestList;
    }

    public Mocktest getMocktestById(String materialId) {
        Mocktest test = null;
        String query = "SELECT testId, testName, testResult, materialId, owner FROM mockTests mts " +
                "JOIN studyMaterial sm ON mts.materialId = sm.materialId " +
                "WHERE testId = ? AND sm.materialType = 3"; // assuming 3 indicates a mock test
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, materialId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String testId = rs.getString("testId");
                    String testName = rs.getString("testName");
                    double testResult = rs.getDouble("testResult");
                    String owner = rs.getString("owner");
                    // Construct a new Mocktest. Adjust constructor as needed.
                    test = new Mocktest(testId, materialId, owner, 3, testName, testResult);
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving Mocktest by materialId: " + materialId, e);
        }
        return test;
    }
    @Override
    public void deleteMockTest(Mocktest test){
        String sql = "DELETE FROM studyMaterial WHERE materialId = ?";

        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, test.getID());

            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();

        }
    }

    @Override
    //For inserting a mock test into the DB
    public void insertMockTest(Mocktest test) {

        Connection conn = null;
        try {
            conn = connection();

            // Step 1: Insert into studyMaterial table with materialType = 3 (mocktest)
            String sqlStudy = "INSERT INTO studyMaterial VALUES (?, ?, ?, ?);";
            PreparedStatement pstStudy = conn.prepareStatement(sqlStudy);
            pstStudy.setString(1, test.getID());
            pstStudy.setString(2, test.getOwner()); // Ensure mocktest has a getOwner() method.
            pstStudy.setString(3, test.getTestName());
            pstStudy.setInt(4, 3);// 3 indicates that the study material is a mock test type

            int affected = pstStudy.executeUpdate();
            if (affected == 0) {
                conn.rollback();
                return;
            }
            // Step 2: Insert into mocktest table with the generated ID.
            String query = "INSERT INTO mockTests VALUES (?, ?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, test.getTestID()); //
            stmt.setString(2, test.getID()); //gets the study material id
            stmt.setString(3, test.getTestName());
            stmt.setBigDecimal(4, test.getTestResult());

            if (stmt.executeUpdate() == 0) {
                conn.rollback();
                return;
            }

            //Step 3: insert into mock questions table
            List<MockQuestion> questions = test.getMocktestQuestions();
            for (int i = 0; i < questions.size(); i++) {
                query = "INSERT INTO mockQuestions VALUES (?, ?, ?, ?,?)";

                try (PreparedStatement preparedStatement = conn.prepareStatement(query)) {

                    preparedStatement.setInt(1, questions.get(i).getQuestionId());
                    preparedStatement.setString(2, test.getTestID());
                    preparedStatement.setString(3, questions.get(i).getQuestion());
                    preparedStatement.setString(4, questions.get(i).getAnswer());
                    preparedStatement.setString(5, questions.get(i).getUserAnswer()); // Assuming user hasn't answered yet

                    preparedStatement.executeUpdate();

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void updateTestResult(Mocktest test) {

        String query = "UPDATE mockTests SET testResult = ? WHERE testId = ?";

        try (Connection conn = connection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {

            preparedStatement.setBigDecimal(1, test.getTestResult());
            preparedStatement.setString(2, test.getTestID()); // Set the testId parameter

            int rowsAffected = preparedStatement.executeUpdate(); //NOT UPDATING
            if (rowsAffected == 0) {
                System.out.println("No rows updated. Check if testId exists.id -" + test.getTestID());
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }


    }


    @Override
    public boolean isTestNameValid(String name) {
        return false;
    }

    @Override
    public void insertTestQuestion(MockQuestion q, Mocktest test) {
    }

    public void insertFlashcardToTest(FlashCard f, Mocktest test) {
    }


}
