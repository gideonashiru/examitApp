package comp3350.examit.business;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.application.Services;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.StudyMaterial;

// This class represents a whole set of flashcards, when a flashcard is created,
// the user can add it to an existing set or create a new one

public class FlashCardSet extends StudyMaterial {


    private final List<FlashCard> flashCardDeck;
    private String deckName;
    private static int deckNumber = 1;


    public FlashCardSet(String name) {

        //force users to name deck
        super();
        setSuperVariables();
        this.flashCardDeck = new ArrayList<>();
        this.deckName = name;
        this.deckNumber = deckNumber;
        deckNumber++;
    }


    public FlashCardSet(String SID ,String username ,int type ,String name) {
        //force users to name deck
        super(SID,username,name,type);
        this.flashCardDeck = new ArrayList<>();
        this.deckName = name;
        this.deckNumber = deckNumber;
        deckNumber++;
    }

    private void setSuperVariables(){
        this.setTitle(this.deckName);
        this.setOwner(Services.getCurrentUser().getUserId());
        this.setType(3);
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

    public void editDeckName(String name) {
        this.deckName = name;
    }

    public List<FlashCard> getFlashCardsSets() {
        return Collections.unmodifiableList(this.flashCardDeck);
    }


}

