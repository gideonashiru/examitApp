package comp3350.examit.business;


import java.util.ArrayList;
import java.util.List;


import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.StudyMaterial;

// This class represents a whole set of flashcards, when a flashcard is created,
// the user can add it to an existing set or create a new one

public class FlashCardSet extends StudyMaterial {


    private final List<FlashCard> flashCardDeck;
    private String deckName;
    private int cardID;

    public FlashCardSet(String name) {

        //force users to name deck
        super();
        this.flashCardDeck = new ArrayList<>();
        this.deckName = name;
        setSuperVariables();
        this.cardID = -1;
    }

    public FlashCardSet(String deckName, String owner) {
        //force users to name deck
        super();
        this.flashCardDeck = new ArrayList<>();
        this.deckName = deckName;
        this.setOwner(owner);

        this.cardID = -1;
        setSuperVariables();
    }

    public FlashCardSet(String SID ,String owner ,int type ,String name) {
        //force users to name deck
        super(SID,owner,name,type);
        this.flashCardDeck = new ArrayList<>();
        this.deckName = name;
    }
    private void setSuperVariables(){
        this.setTitle(this.deckName);
        this.setType(1);
    }

    public int incrementCardID(){
        return this.cardID++;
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

    public List<FlashCard> getflashCards() {
        return this.flashCardDeck;
    }


}

