package comp3350.srsys.persistence;

import java.util.List;

import comp3350.srsys.objects.FlashCard;
import comp3350.srsys.business.FlashCardSet;

public interface FlashCardPersistence {

    List<FlashCardSet> getFlashCardsSets();

    public void insertFlashcard(final FlashCard card, final FlashCardSet cardSet);
    public void insertCardSet(final FlashCardSet cardSet);
}
