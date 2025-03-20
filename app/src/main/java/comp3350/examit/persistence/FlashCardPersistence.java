package comp3350.examit.persistence;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.business.FlashCardSet;

public interface FlashCardPersistence {


    // ************** REQUIRED DB METHODS TO USE ***************//
    FlashCardSet getFlashCardSetById(String setId); // get a flashCardSet by giving an ID
    ArrayList<FlashCard> getList(String setId); // get List of FlashCards by giving the setId
    public void insertCardSet(final FlashCardSet cardSet);  // insert a flashCardSet
    public void insertFlashcard(final FlashCard card, final FlashCardSet cardSet); // insert flashcard in a set
    public void removeCardSet(final FlashCardSet cardSet);  // remove a flashCardSet
    boolean removeFlashCard(int flashcardId); // delete FlashCard

    //***********************************************************//



    //********************* OTHER HELPER METHODS ********************//
    List<FlashCardSet> getFlashCardSets(); //get all flashCardSets from DB
    public boolean isSetNameValid(String name); // helper method


}
