package comp3350.examit.persistence;

import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.FlashCardSet;

public interface FlashCardPersistence {

    List<FlashCardSet> getFlashCardsSets();
    public void insertFlashcard(final FlashCard card, final FlashCardSet cardSet);
    public void insertCardSet(final FlashCardSet cardSet);
    public boolean isSetNameValid(String name);
    public void removeCardSet(final FlashCardSet cardSet);
}
