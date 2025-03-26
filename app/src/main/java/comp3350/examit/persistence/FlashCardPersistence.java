package comp3350.examit.persistence;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.business.FlashCardSet;

public interface FlashCardPersistence {

    List<FlashCardSet> getCurrentUserFlashCardSets(String currentUserID);
    public FlashCardSet getFlashCardFromMatId(String materialID);
    public void insertFlashcard(final FlashCard card, final FlashCardSet cardSet);
    public void insertCardSet(final FlashCardSet cardSet);

    ArrayList<FlashCard> getList(int setId); // Retrieves flashcards by flashcard set ID.

    // Deletes a flashcard by its ID.
    public void deleteFlashCard(FlashCardSet set, FlashCard card);

    public void removeCardSet(final FlashCardSet cardSet);

    public void updateSetName(FlashCardSet cardSet, String name);
    public void updateFlashCard(FlashCardSet set, FlashCard flashCard,String q, String a);

    boolean insertFlashCard(FlashCard flashCard, int setId);

    boolean updateFlashCard(FlashCard flashCard, int flashcardId);

    boolean deleteFlashCard(int flashcardId);
}
