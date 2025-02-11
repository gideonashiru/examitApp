package comp3350.srsys.tests.objects;


import junit.framework.TestCase;
import org.junit.Test;
import static org.junit.Assert.*;

import comp3350.srsys.objects.FlashCard;


public class FlashCardTest {


    @Test
    public void testFlashCard(){
        FlashCard card;
        System.out.println("\nStarting test flashCard");
        card = new FlashCard("How much wood could a woodchuck chuck?","a lot");
        assertNotNull(card);
        assertEquals("How much wood could a woodchuck chuck?", card.getQuestion());
        assertEquals("a lot", card.getAnswer());

        card.EditQuestion("Are the lakers making NBA finals");
        assertEquals("Are the lakers making NBA finals", card.getQuestion());

        card.setAnswer("Yes");
        assertEquals("Yes",card.getAnswer());
        System.out.println("Finished test flashcard");

    }

}
