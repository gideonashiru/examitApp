package comp3350.examit.business;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import android.content.Context;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.FlashCardSet;
import comp3350.examit.persistence.FlashCardPersistence;

public class FlashCardManagerTest {

    @Mock
    private FlashCardPersistence flashCardPersistence;

    @Mock
    private Context context;

    private FlashCardManager flashCardManager;
    private List<FlashCardSet> flashCardSets;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        flashCardManager = new FlashCardManager(context, flashCardPersistence);
        flashCardSets = new ArrayList<>();
    }

    @Test
    public void testCreateFlashcardSet() {

        FlashCardManager tempManager = spy(flashCardManager);
        doNothing().when(tempManager).showToast(anyString()); // Ignore the Toast call

        tempManager.createFlashcardSet(flashCardSets, "New Set", "", "User1");
        assertEquals(1, flashCardSets.size());
        assertEquals("New Set", flashCardSets.get(0).getDeckName());
        verify(flashCardPersistence).insertCardSet(any(FlashCardSet.class));
    }

    @Test
    public void testIsSetNameValid() {
        flashCardSets.add(new FlashCardSet("Existing Set", "User1"));
        when(flashCardPersistence.getCurrentUserFlashCardSets("User1")).thenReturn(flashCardSets);

        assertFalse(flashCardManager.isSetNameValid("Existing Set", "User1"));
        assertTrue(flashCardManager.isSetNameValid("New Set", "User1"));
    }

    @Test
    public void testSaveFlashcard() {
        FlashCardSet set = new FlashCardSet("Set1", "User1");
        flashCardSets.add(set);

        FlashCardManager tempManager = spy(flashCardManager);
        doNothing().when(tempManager).showToast(anyString()); // Ignore the Toast call

        boolean result = tempManager.saveFlashcard("Q1", "A1", 0, flashCardSets);
        assertTrue(result);
        assertEquals(1, set.getflashCards().size());
        verify(flashCardPersistence).insertFlashcard(any(FlashCard.class), eq(set));
    }

    @Test
    public void testDeleteFlashCardSet() {
        FlashCardSet set = new FlashCardSet("Set1", "User1");
        flashCardSets.add(set);

        flashCardManager.deleteFlashCardSet(flashCardSets, set);
        assertTrue(flashCardSets.isEmpty());
        verify(flashCardPersistence).removeCardSet(set);
    }

    @Test
    public void testDeleteFlashCard() {
        FlashCardSet set = new FlashCardSet("Set1", "User1");
        FlashCard card = new FlashCard("Q1", "A1", 0);
        set.addFlashcard(card);

        flashCardManager.deleteFlashCard(set, card);

        assertTrue(set.getflashCards().isEmpty());
        verify(flashCardPersistence).deleteFlashCard(set, card);
    }

    @Test
    public void testRenameDeck() {
        FlashCardSet set = new FlashCardSet("Old Name", "User1");
        flashCardManager.renameDeck(set, "New Name");

        assertEquals("New Name", set.getDeckName());
        verify(flashCardPersistence).updateSetName(set, "New Name");
    }

    @Test
    public void testEditFlashCard() {
        FlashCardSet set = new FlashCardSet("Set1", "User1");
        FlashCard card = new FlashCard("Old Q", "Old A", 0);

        flashCardManager.editFlashCard(set, card, "New Q", "New A");

        assertEquals("New Q", card.getQuestion());
        assertEquals("New A", card.getAnswer());
        verify(flashCardPersistence).updateFlashCard(set, card, "New Q", "New A");
    }
}
