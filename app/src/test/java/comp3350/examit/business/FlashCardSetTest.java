package comp3350.examit.business;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.FlashCardSet;

public class FlashCardSetTest {
    private FlashCardSet flashCardSet;

    @Before
    public void setUp() {
        flashCardSet = new FlashCardSet("Test Deck", "User1");
    }

    @Test
    public void testDeckInitialization() {
        assertEquals("Test Deck", flashCardSet.getDeckName());
        assertTrue(flashCardSet.getflashCards().isEmpty());
    }

    @Test
    public void testAddFlashCard() {
        FlashCard flashCard = new FlashCard("Question 1", "Answer 1");
        flashCardSet.addFlashcard(flashCard);
        List<FlashCard> cards = flashCardSet.getflashCards();

        assertEquals(1, cards.size());
        assertEquals("Question 1", cards.get(0).getQuestion());
    }

    @Test
    public void testRemoveFlashCard() {
        FlashCard flashCard = new FlashCard("Question 1", "Answer 1");
        flashCardSet.addFlashcard(flashCard);
        flashCardSet.removeFlashcard(flashCard);

        assertTrue(flashCardSet.getflashCards().isEmpty());
    }

    @Test
    public void testEditDeckName() {
        flashCardSet.editDeckName("New Deck Name");
        assertEquals("New Deck Name", flashCardSet.getDeckName());
    }

    @Test
    public void testIncrementCardID() {
        int firstID = flashCardSet.incrementCardID();
        int secondID = flashCardSet.incrementCardID();

        assertEquals(0, firstID);
        assertEquals(1, secondID);
    }
}
