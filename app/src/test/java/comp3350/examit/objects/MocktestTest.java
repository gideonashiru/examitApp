package comp3350.examit.objects;

import org.junit.Before;
import org.junit.Test;
//import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.*;


import java.util.List;

import comp3350.examit.business.MockTestManager;

public class MocktestTest {

    private Mocktest mocktest;
    private MockQuestion question1;
    private MockQuestion question2;
    private FlashCard card1;

    @Before
    public void setUp() {
        System.out.println("Setting up the test...");
//        question1 = new MockQuestion("What is 2 + 2?", "4");
//        question2 = new MockQuestion("What is the capital of France?", "Paris");
        card1 = new FlashCard("What is Java?", "A programming language");

     //  mocktest = MockTestManager. new Mocktest("Math and Geo Test");

    }


    @Test
    public void testAddTestQuestion() {
        mocktest.addTestQuestion(question1);
        mocktest.addTestQuestion(question2);

        List<MockQuestion> questions = mocktest.getMocktestQuestions();

        assertEquals(2, questions.size());
        assertTrue(questions.contains(question1));
        assertTrue(questions.contains(question2));
    }

    @Test
    public void testAddFlashcardToTest() {
        //mocktest.addflashcardtotest(card1);

        List<MockQuestion> questions = mocktest.getMocktestQuestions();

        assertEquals(1, questions.size());
        assertEquals("What is Java?", questions.get(0).getQuestion());
        assertEquals("A programming language", questions.get(0).getAnswer());
    }

    @Test
    public void testRemoveQuestion() {

        mocktest.addTestQuestion(question1);
        mocktest.addTestQuestion(question2);

        mocktest.removeQuestion(question1);

        List<MockQuestion> questions = mocktest.getMocktestQuestions();

        assertEquals(1, questions.size());
        assertFalse(questions.contains(question1));
        assertTrue(questions.contains(question2));
    }


    @Test
    public void testGetTestName() {
        assertEquals("Math and Geo Test", mocktest.getTestName());
    }



}
