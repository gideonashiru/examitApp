package comp3350.examit.tests.objects;

import comp3350.examit.objects.TestQuestion;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestQuestionTest {

    private TestQuestion testQuestion;

    @Before
    public void setUp() {
        testQuestion = new TestQuestion("What is 2 + 2?", "4");
    }

    @Test
    public void testGetQuestion() {
        assertEquals("What is 2 + 2?", testQuestion.getQuestion());
    }

    @Test
    public void testGetAnswer() {
        assertEquals("4", testQuestion.getAnswer());
    }

    @Test
    public void testSetUserAnswer() {
        testQuestion.setUserAnswer("4");
        assertTrue(testQuestion.checkAnswer());

        testQuestion.setUserAnswer("5");
        assertFalse(testQuestion.checkAnswer());
    }

    @Test
    public void testCheckAnswer() {
        testQuestion.setUserAnswer("4");
        assertTrue(testQuestion.checkAnswer());

        testQuestion.setUserAnswer("3");
        assertFalse(testQuestion.checkAnswer());
    }

    @Test
    public void testResetUserAnswer() {
        testQuestion.setUserAnswer("4");
        testQuestion.resetUserAnswer();
        assertFalse(testQuestion.checkAnswer());
    }
}
