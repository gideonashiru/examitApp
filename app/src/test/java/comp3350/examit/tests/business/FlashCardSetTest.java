package comp3350.examit.tests.business;

import org.junit.Test;
import static org.junit.Assert.*;

import comp3350.examit.business.FlashCardSet;
import comp3350.examit.utilities.Constants;
import comp3350.examit.objects.FlashCard;

public class FlashCardSetTest {

    private FlashCardSet cardSet;


    @Test
    public void testConstructor(){
        FlashCard flashCard1 = new FlashCard("Hi","hello");
        FlashCard flashCard2 = new FlashCard("HIIII","hello");

        cardSet = new FlashCardSet(Constants.NO_CARDSET_NAME_GIVEN);
        assertTrue(cardSet.getDeckName().startsWith("Deck #"));

        cardSet = new FlashCardSet("COMP 3350 MIDTERM");
        assertEquals(cardSet.getDeckName(), "COMP 3350 MIDTERM");

        cardSet.addFlashcard(flashCard1);
        assertEquals(1, cardSet.getFlashCardsSets().size());
        assertEquals(flashCard1, cardSet.getFlashCardsSets().get(0));


        cardSet.addFlashcard(flashCard2);
        cardSet.removeFlashcard(flashCard1);
        assertEquals(1, cardSet.getFlashCardsSets().size());
        assertEquals(flashCard2, cardSet.getFlashCardsSets().get(0));

        cardSet.addFlashcard(flashCard1);
        cardSet.addFlashcard(flashCard2);
        assertEquals(3, cardSet.getFlashCardsSets().size());

    }

}
