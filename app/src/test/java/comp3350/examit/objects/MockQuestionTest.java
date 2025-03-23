package comp3350.examit.objects;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class MockQuestionTest {

    private MockQuestion mockQuestion;

    @Before
    public void setUp() {
      //  mockQuestion = new MockQuestion("What is 2 + 2?", "4");
    }

    @Test
    public void testGetQuestion() {
        assertEquals("What is 2 + 2?", mockQuestion.getQuestion());
    }

    @Test
    public void testGetAnswer() {
        assertEquals("4", mockQuestion.getAnswer());
    }

    @Test
    public void testSetUserAnswer() {
        mockQuestion.setUserAnswer("4");
        assertTrue(mockQuestion.checkAnswer());

        mockQuestion.setUserAnswer("5");
        assertFalse(mockQuestion.checkAnswer());
    }

    @Test
    public void testCheckAnswer() {
        mockQuestion.setUserAnswer("4");
        assertTrue(mockQuestion.checkAnswer());

        mockQuestion.setUserAnswer("3");
        assertFalse(mockQuestion.checkAnswer());
    }

    @Test
    public void testResetUserAnswer() {
        mockQuestion.setUserAnswer("4");
        mockQuestion.resetUserAnswer();
        assertFalse(mockQuestion.checkAnswer());
    }
}
