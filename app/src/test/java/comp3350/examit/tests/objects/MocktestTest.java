package comp3350.examit.tests.objects;

import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
//import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.TestQuestion;

public class MocktestTest {

    private Mocktest mocktest;
    private TestQuestion question1;
    private TestQuestion question2;
    private FlashCard card1;

    @Before
    public void setUp() {
        System.out.println("Setting up the test...");
        question1 = new TestQuestion("What is 2 + 2?", "4");
        question2 = new TestQuestion("What is the capital of France?", "Paris");
        card1 = new FlashCard("What is Java?", "A programming language");

        mocktest = new Mocktest("Math and Geo Test");

//        mocktest.addTestquestion(question1);
//        mocktest.addTestquestion(question2);


    }


    @Test
    public void testAddTestQuestion() {
        mocktest.addTestquestion(question1);
        mocktest.addTestquestion(question2);

        List<TestQuestion> questions = mocktest.getMocktestQuestions();

        assertEquals(2, questions.size());
        assertTrue(questions.contains(question1));
        assertTrue(questions.contains(question2));
    }

    @Test
    public void testAddFlashcardToTest() {
        mocktest.addFlashcardtoTest(card1);

        List<TestQuestion> questions = mocktest.getMocktestQuestions();

        assertEquals(1, questions.size());
        assertEquals("What is Java?", questions.get(0).getQuestion());
        assertEquals("A programming language", questions.get(0).getAnswer());
    }

    @Test
    public void testRemoveQuestion() {

        mocktest.addTestquestion(question1);
        mocktest.addTestquestion(question2);

        mocktest.removeQuestion(question1);

        List<TestQuestion> questions = mocktest.getMocktestQuestions();

        assertEquals(1, questions.size());
        assertFalse(questions.contains(question1));
        assertTrue(questions.contains(question2));
    }

    @Test
    public void testGradeQuestions() {

        question1.setUserAnswer("4");  // Correct
        question2.setUserAnswer("Paris");  // Correct

        List<TestQuestion> testQuestions = Arrays.asList(question1, question2);

        int score = mocktest.gradeQuestions(testQuestions);

        assertEquals(2, score);
    }

    @Test
    public void testCalculateTestResult() {

        int score = 2;
        int total = 2;

        double result = mocktest.calculateTestResult(score, total);

        assertEquals(100.0, result);
    }


    @Test
    public void testGetTestName() {
        assertEquals("Math and Geo Test", mocktest.getTestName());
    }

    @Test
    public void testGetTestResult() {
        mocktest.calculateTestResult(1, 2);
        assertEquals(50.0, mocktest.getTestResult());
    }
}
