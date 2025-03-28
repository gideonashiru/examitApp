package comp3350.examit.objects;

import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.Assert.*;

public class MocktestTest {

    private Mocktest mocktest;
    private MockQuestion mockQuestion;

    @Before
    public void setUp() {
        // Initialize Mocktest and MockQuestion before each test
        mocktest = new Mocktest("Sample Test", "TestOwner");
        mockQuestion = new MockQuestion("What is 2 + 2?", "4", 1);
    }

    @Test
    public void testConstructorWithTestNameAndOwner() {
        assertNotNull(mocktest);
        assertEquals("Sample Test", mocktest.getTestName());
        assertEquals("TestOwner", mocktest.getOwner());
    }

    @Test
    public void testAddTestQuestion() {
        mocktest.addTestQuestion(mockQuestion);
        List<MockQuestion> questions = mocktest.getMocktestQuestions();
        assertTrue(questions.contains(mockQuestion));
        assertEquals(1, questions.size());
    }

    @Test
    public void testRemoveTestQuestion() {
        mocktest.addTestQuestion(mockQuestion);
        mocktest.removeQuestion(mockQuestion);
        List<MockQuestion> questions = mocktest.getMocktestQuestions();
        assertFalse(questions.contains(mockQuestion));
        assertEquals(0, questions.size());
    }

    @Test
    public void testSetTestResult() {
        mocktest.setTestResult(85.5);
        assertEquals(BigDecimal.valueOf(85.5), mocktest.getTestResult());
    }

    @Test
    public void testGetTestResult() {
        mocktest.setTestResult(75.0);
        assertEquals(BigDecimal.valueOf(75.0), mocktest.getTestResult());
    }

    @Test
    public void testGetMocktestQuestions() {
        mocktest.addTestQuestion(mockQuestion);
        List<MockQuestion> questions = mocktest.getMocktestQuestions();
        assertEquals(1, questions.size());
        assertEquals(mockQuestion, questions.get(0));
    }

    @Test
    public void testSuperClassMethods() {
        assertNotNull(mocktest.getID()); // Assuming StudyMaterial's getID() works
    }
}
