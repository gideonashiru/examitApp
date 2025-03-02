package comp3350.examit.business;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.objects.Constants;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.StudyMaterial;

// This class represents a whole set of flashcards, when a flashcard is created,
// the user can add it to an existing set or create a new one

public class FlashCardSet extends StudyMaterial {

    private final List<FlashCard> flashCardDeck;
    private String deckName;
    private static int deckNumber = 1;


    public FlashCardSet(String name) {

        this.flashCardDeck = new ArrayList<>();

        // If the user does not assign the deck a name
        // It will be assigned a generic name [Deck #1,2,...]
        if(name.equals(Constants.NO_CARDSET_NAME_GIVEN)){
            this.deckName = "Deck #"+ deckNumber;
            deckNumber++;
        }else{
            this.deckName = name;
        }
    }

    public void addFlashcard(FlashCard flashcard) {
        this.flashCardDeck.add(flashcard);
    }

    public void removeFlashcard(FlashCard flashcard) {
        flashCardDeck.remove(flashcard);
    }

    public String getDeckName() {
        return this.deckName;
    }

    public List<FlashCard> getFlashCardsSets(){
        return Collections.unmodifiableList(this.flashCardDeck);
    }


}

