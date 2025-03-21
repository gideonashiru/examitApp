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
        System.out.println("started but was empty");

        List<Mocktest> mocktestList = new ArrayList<>();
        String query = "SELECT testId, testName, testResult, materialId, owner FROM mockTests mts " +
                "JOIN studyMaterial sm ON mts.testId = sm.materialId";

        try (Connection conn = connection();
                PreparedStatement stmt = conn.prepareStatement(query);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                String testId = rs.getString("testId");
                String testName = rs.getString("testName");
                double testResult = rs.getDouble("testResult");
                String owner = rs.getString("owner");
                Mocktest test = new Mocktest(testId, owner, 3, testName, testResult); // creates mock test

                // now get and add its questions
                query = "SELECT * FROM mockQuestions WHERE testId = ?";

                try ( PreparedStatement stmt2 = conn.prepareStatement(query)) {

                    stmt2.setString(1, testId); // Set the testId parameter

                    try (ResultSet rs2 = stmt2.executeQuery()) { // Execute the query and retrieve results
                        while (rs2.next()) {

                            String question = rs2.getString("question");
                            String answer = rs2.getString("answer"); // Example column
                            String userAnswer = rs2.getString("userAnswer");

                            MockQuestion mQ = new MockQuestion(question, answer);
                            test.addTestQuestion(mQ);
                        }
                    }
                } catch (SQLException e) {
                    // idk ADD SUM HERE
                }

                mocktestList.add(test); // add created test to List of all tests
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Collections.unmodifiableList(mocktestList);
    }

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
    //For inserting new mock tests into DB
    public void insertMockTest(Mocktest test) {

        System.out.println("came here");

        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);
            // Step 1: Insert into studyMaterial table with materialType = 3 (mocktest)
            String sqlStudy = "INSERT INTO PUBLIC.studyMaterial (materialId, owner, title, materialType) " + //
                    "VALUES (?, ?, ?, ?);";
            PreparedStatement pstStudy = conn.prepareStatement(sqlStudy, Statement.RETURN_GENERATED_KEYS);

            pstStudy.setString(1, test.getID());
            pstStudy.setString(2, test.getOwner()); // Ensure mocktest has a getOwner() method.
            pstStudy.setString(3, test.getTestName());
            pstStudy.setInt(4, 3);

            int affected = pstStudy.executeUpdate();
            if (affected == 0) {
                conn.rollback();
                return;
            }
            System.out.println("inserting to study material worked id -"+ test.getID()+" owner- "+ test.getOwner()+" name- " +test.getTestName()+" " );

            // Step 2: Insert into mocktest table with the generated ID.
            String query = "INSERT INTO mockTests (testId, testName, testResult) VALUES (?, ?,?)";

            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, test.getID());
            stmt.setString(2, test.getTestName());
            stmt.setDouble(3, test.getTestResult());

            if (stmt.executeUpdate() == 0) {
                conn.rollback();
                return;
            }else
                System.out.println("inserting to mock test worked id -"+ test.getID()+" result- "+ test.getTestResult()+" name- " +test.getTestName()+" " );

            //Step 3: insert into mock questions table
            List<MockQuestion> questions = test.getMocktestQuestions();

            for (int i = 0; i < questions.size() ; i++) {

                query = "INSERT INTO PUBLIC.mockQuestions (testId, question, answer, userAnswer) VALUES (?, ?, ?, ?)";

                try ( PreparedStatement preparedStatement = conn.prepareStatement(query)) {

                    preparedStatement.setString(1, test.getID());
                    preparedStatement.setString(2, questions.get(i).getQuestion());
                    preparedStatement.setString(3, questions.get(i).getAnswer());
                    preparedStatement.setString(4, questions.get(i).getUserAnswer()); // Assuming user hasn't answered yet

                    int rowsInserted = preparedStatement.executeUpdate();
                    if (rowsInserted > 0) {
                        System.out.println("each question inserted - "+questions.get(i).getQuestion()+" Question inserted successfully!");
                    }

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }


            //COMMITING QUERIES HERE!!
            conn.commit();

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

    //For inserting single questions into already existing mock tests
    public void insertTestQuestion(MockQuestion q, Mocktest test) {
        // GET THE TEST ID FIRST
        String testId = "";
        String query = "SELECT testId FROM mockTests WHERE testName = ?";

        try (Connection connection = connection();
             PreparedStatement stmt = connection.prepareStatement(query)) {
             stmt.setString(1, test.getTestName());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    testId = rs.getString("testId"); // Return the found testId
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        query = "INSERT INTO PUBLIC.mockQuestions (testId, question, answer, userAnswer) VALUES (?, ?, ?, ?)";

        try (Connection connection = connection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, testId);
            stmt.setString(2, q.getQuestion());
            stmt.setString(3, q.getAnswer());
            stmt.setString(4, ""); // Assuming user hasn't answered yet

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Question inserted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertFlashcardToTest(FlashCard f, Mocktest test) {
        MockQuestion mockQuestion = new MockQuestion(f.getQuestion(), f.getAnswer());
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
