package comp3350.examit.business;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.application.Services;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.StudyMaterial;

// This class represents a whole set of flashcards, when a flashcard is created,
// the user can add it to an existing set or create a new one

public class FlashCardSet extends StudyMaterial {


    private final List<FlashCard> flashCardDeck;
    private String deckName;

    public FlashCardSet(String name) {

        //force users to name deck
        super();
        this.flashCardDeck = new ArrayList<>();
        this.deckName = name;
        setSuperVariables();
    }

    public FlashCardSet(String name, String owner) {
        //force users to name deck
        super();
        this.flashCardDeck = new ArrayList<>();
        this.deckName = name;
        this.setOwner(owner);

        setSuperVariables();
    }

    public FlashCardSet(String SID ,String username ,int type ,String name) {
        //force users to name deck
        super(SID,username,name,type);
        this.flashCardDeck = new ArrayList<>();
        this.deckName = name;
    }
    private void setSuperVariables(){
        this.setTitle(this.deckName);
        this.setType(1);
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

