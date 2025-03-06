package comp3350.examit.persistence;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.business.FlashCardSet;

public interface FlashCardPersistence {

    List<FlashCardSet> getFlashCardsSets();

    public void insertFlashcard(final FlashCard card, final FlashCardSet cardSet);
    public void insertCardSet(final FlashCardSet cardSet);

    ArrayList<FlashCard> getList(int setId); // Retrieves flashcards by flashcard set ID.
    boolean insertFlashCard(FlashCard flashCard, int setId);
    boolean updateFlashCard(FlashCard flashCard, int flashcardId);
    boolean deleteFlashCard(int flashcardId);
    public boolean isSetNameValid(String name);
    public void removeCardSet(final FlashCardSet cardSet);
}
