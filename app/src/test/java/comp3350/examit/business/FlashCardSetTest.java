package comp3350.examit.business;

import org.junit.Test;
import static org.junit.Assert.*;

import comp3350.examit.objects.FlashCard;

public class FlashCardSetTest {

    private FlashCardSet cardSet;


    @Test
    public void testConstructor(){
        FlashCard flashCard1 = new FlashCard("Hi","hello");
        FlashCard flashCard2 = new FlashCard("HIIII","hello");


        cardSet = new FlashCardSet("COMP 3350 MIDTERM", "me");
        assertEquals(cardSet.getDeckName(), "COMP 3350 MIDTERM");

        cardSet.addFlashcard(flashCard1);
        assertEquals(1, cardSet.getflashCards().size());
        assertEquals(flashCard1, cardSet.getflashCards().get(0));


        cardSet.addFlashcard(flashCard2);
        cardSet.removeFlashcard(flashCard1);
        assertEquals(1, cardSet.getflashCards().size());
        assertEquals(flashCard2, cardSet.getflashCards().get(0));

        cardSet.addFlashcard(flashCard1);
        cardSet.addFlashcard(flashCard2);
        assertEquals(3, cardSet.getflashCards().size());

    }

}
