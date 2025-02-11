package comp3350.srsys.business;

import comp3350.srsys.objects.FlashCardSet;

import java.util.ArrayList;
import java.util.List;
/*
* This is the bigger list of flash cards deck
* it will contain every deck of flash cards that a user has.
*
*  */
public class ListOfFlashcardSets {

    private final List<FlashCardSet> listsOfDecks;

    public ListOfFlashcardSets(){
        this.listsOfDecks = new ArrayList<>();
    }

    public void addCardDeck(FlashCardSet cardDeck) {
        this.listsOfDecks.add(cardDeck);
    }

    //Returns the index of the deck you want
    private int findDeck(FlashCardSet cardDeck) {

        int result = -1;
        for (int i = 0; i < listsOfDecks.size(); i++) {
            if (listsOfDecks.get(i).getDeckName().equals(cardDeck.getDeckName()))
                return i;
        }
        return result;
    }

    public boolean removeCardDeck(FlashCardSet cardDeck) {

       boolean result = false;
       int index =  findDeck(cardDeck);

        if ( index != -1) {
            this.listsOfDecks.remove(index);
            result = true;
        }

        return result;
    }






}