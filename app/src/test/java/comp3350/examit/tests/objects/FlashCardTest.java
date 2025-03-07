package comp3350.examit.tests.objects;

import comp3350.examit.objects.FlashCard;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class FlashCardTest {

    private FlashCard flashCard;

    @Before
    public void setUp() {
        flashCard = new FlashCard("What is Java?", "A programming language");
    }

    @Test
    public void testGetQuestion() {
        assertEquals("What is Java?", flashCard.getQuestion());
    }

    @Test
    public void testGetAnswer() {
        assertEquals("A programming language", flashCard.getAnswer());
    }

    @Test
    public void testEditQuestion() {
        flashCard.EditQuestion("What is Python?", "Another programming language");
        assertEquals("What is Python?", flashCard.getQuestion());
        assertEquals("Another programming language", flashCard.getAnswer());
    }

    @Test
    public void testSetAnswer() {
        flashCard.setAnswer("A coffee brand");
        assertEquals("A coffee brand", flashCard.getAnswer());
    }

}
