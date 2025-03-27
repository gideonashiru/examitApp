package comp3350.examit.business;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import android.content.Context;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.MockQuestion;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.persistence.MocktestPersistence;

public class MockTestManagerTest {

    @Mock
    private MocktestPersistence mocktestPersistence;

    private MockTestManager mockTestManager;
    private List<Mocktest> mockTestList;
    private Mocktest mockTest;
    private FlashCard flashCard;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this); // Initialize mocks
        mockTestManager = new MockTestManager(mock(Context.class), mocktestPersistence); // Mock Context

        // Sample data for the tests
        mockTestList = new ArrayList<>();
        mockTest = new Mocktest("Test 1", "User1");
        flashCard = new FlashCard("Question", "Answer", 1); // Example flashcard
    }

    @Test
    public void testAddMocktest() {
        // Mock the insert behavior
        doNothing().when(mocktestPersistence).insertMockTest(any(Mocktest.class));

        // Add a mock test
        mockTestManager.addMocktest(mockTest);

        // Verify the method was called
        verify(mocktestPersistence, times(1)).insertMockTest(mockTest);
    }

    @Test
    public void testIsTestNameValid_ValidName() {
        // Simulate no tests with the same name in the DB
        when(mocktestPersistence.getMocktestList("User1")).thenReturn(mockTestList);

        boolean isValid = mockTestManager.isTestNameValid("Test 1", "User1");

        assertTrue(isValid); // Name is valid
    }

    @Test
    public void testIsTestNameValid_InvalidName() {
        // Simulate a test with the same name in the DB
        mockTestList.add(mockTest);
        when(mocktestPersistence.getMocktestList("User1")).thenReturn(mockTestList);

        boolean isValid = mockTestManager.isTestNameValid("Test 1", "User1");

        assertFalse(isValid); // Name already exists
    }

    @Test
    public void testAddCardtoTest() {
        // Simulate adding the flashcard to the test
        mockTestManager.addCardtoTest(mockTest, flashCard);

        // Verify that the flashcard was added to the mock test's list
        assertEquals(1, mockTest.getMocktestQuestions().size());
        assertEquals(flashCard.getQuestion(), mockTest.getMocktestQuestions().get(0).getQuestion());
    }

    @Test
    public void testDeleteMockTest() {
        // Add a mock test to the list
        mockTestList.add(mockTest);
        when(mocktestPersistence.getMocktestList("User1")).thenReturn(mockTestList);

        // Simulate the delete behavior
        doNothing().when(mocktestPersistence).deleteMockTest(any(Mocktest.class));

        mockTestManager.deleteMockTest(mockTest, mockTestList);

        // Verify the method was called and the test was removed from the list
        verify(mocktestPersistence, times(1)).deleteMockTest(mockTest);
        assertEquals(0, mockTestList.size()); // Test list should be empty
    }

    @Test
    public void testGradeQuestions() {
        // Create some mock questions and add them to the test
        MockQuestion mockQuestion1 = new MockQuestion("Q1", "A1", 1);
        mockQuestion1.setUserAnswer("A1"); // Correct answer
        MockQuestion mockQuestion2 = new MockQuestion("Q2", "A2", 2);
        mockQuestion2.setUserAnswer("A3"); // Incorrect answer

        List<MockQuestion> questions = new ArrayList<>();
        questions.add(mockQuestion1);
        questions.add(mockQuestion2);

        //mockTest.setMocktestQuestions(questions);

        int score = mockTestManager.gradeQuestions(questions);

        assertEquals(1, score); // Only 1 question is correct
    }

    @Test
    public void testCalculateTestResult() {
        // Assume the test score is 1 out of 2
        Mocktest test = new Mocktest("Test 1", "User1");
        test.setTestResult(-1.0); // Default score - means test is not yet taken
        int score = 1;
        int total = 2;

        // Simulate the calculate test result
        mockTestManager.calculateTestResult(test, score, total);

        // Verify the test result was updated
        assertEquals(0, test.getTestResult().compareTo(BigDecimal.valueOf(50.0)));
    }


    @Test
    public void testGetSubstituteAnswers() {
        // Create some flashcards
        FlashCard flashCard1 = new FlashCard("Q1", "A1", 1);
        FlashCard flashCard2 = new FlashCard("Q2", "A2", 2);
        FlashCard flashCard3 = new FlashCard("Q3", "A3", 3);
        FlashCard flashCard4 = new FlashCard("Q4", "A4", 4);
        FlashCard flashCard5 = new FlashCard("Q5", "A5", 4);

        mockTestManager.addCardtoTest(mockTest,flashCard1);
        mockTestManager.addCardtoTest(mockTest,flashCard2);
        mockTestManager.addCardtoTest(mockTest,flashCard3);
        mockTestManager.addCardtoTest(mockTest,flashCard4);
        mockTestManager.addCardtoTest(mockTest,flashCard5);

        // Get substitute answers for the first question
        List<String> substituteAnswers = mockTestManager.getSubstituteAnswers(mockTest, 0);

        // Verify that we have 4 answers (3 incorrect + 1 correct) shuffled
        assertEquals(4, substituteAnswers.size());
        assertTrue(substituteAnswers.contains("A1")); // Correct answer should be included
    }
}
