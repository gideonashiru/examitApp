package comp3350.examit.objects;

import org.junit.Before;
import org.junit.Test;


import static org.junit.jupiter.api.Assertions.*;

public class MockQuestionTest {

    private MockQuestion mockQuestion;

    @Before
    public void setUp() {
        // This will run before each test to initialize a MockQuestion instance
        mockQuestion = new MockQuestion("What is 2 + 2?", "4", 1);
    }

    @Test
    public void testGetQuestion() {
        assertEquals("What is 2 + 2?", mockQuestion.getQuestion(), "Question should be 'What is 2 + 2?'");
    }

    @Test
    public void testGetAnswer() {
        assertEquals("4", mockQuestion.getAnswer(), "Answer should be '4'");
    }

    @Test
    public void testGetUserAnswerInitiallyEmpty() {
        assertEquals("", mockQuestion.getUserAnswer(), "User's answer should initially be empty");
    }

    @Test
    public void testSetUserAnswer() {
        mockQuestion.setUserAnswer("4");
        assertEquals("4", mockQuestion.getUserAnswer(), "User's answer should be set to '4'");
    }

    @Test
    public void testCheckAnswerCorrect() {
        mockQuestion.setUserAnswer("4");
        assertTrue(mockQuestion.checkAnswer(), "The answer should be correct");
    }

    @Test
    public void testCheckAnswerIncorrect() {
        mockQuestion.setUserAnswer("5");
        assertFalse(mockQuestion.checkAnswer(), "The answer should be incorrect");
    }

    @Test
    public void testResetUserAnswer() {
        mockQuestion.setUserAnswer("4");
        mockQuestion.resetUserAnswer();
        assertEquals("", mockQuestion.getUserAnswer(), "User's answer should be reset to empty");
    }

    @Test
    public void testGetQuestionId() {
        assertEquals(1, mockQuestion.getQuestionId(), "Initial question ID should be 1");
    }
}
