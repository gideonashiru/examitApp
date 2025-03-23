package comp3350.examit.business;

import android.app.AlertDialog;
import android.content.Context;
import android.widget.Toast;

import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.application.Services;

public class FlashCardManager {
    private final FlashCardPersistence flashCardPersistence;
    private final Context context ;


    public FlashCardManager(Context context) {
        this.context = context;
        this.flashCardPersistence = Services.getFcPersistence();

    }


    public List<FlashCardSet> getFlashCardSets() {
        return this.flashCardPersistence.getFlashCardSets();
    }


    public void createFlashcardSet(List<FlashCardSet> sets, String newSetName) {

            FlashCardSet newSet = new FlashCardSet(newSetName, Services.getCurrentUser().getUserId() );
            sets.add(newSet);
            flashCardPersistence.insertCardSet(newSet);
            showToast("Your flashcard '" + newSetName + "' is created!");
    }

    public boolean isSetNameValid(String name) {

        List<FlashCardSet> allCardSets = flashCardPersistence.getFlashCardSets();
        boolean result = true;
        int index = 0;

        while (index < allCardSets.size()) {
            if (allCardSets.get(index).getDeckName().equals(name)) {
                result = false;
                index = allCardSets.size() + 1;
            }
            index++;
        }
        return result;
    }

    public boolean saveFlashcard(String question, String answer, int selectedPosition, List<FlashCardSet> flashcardSets) {
        if (question.isEmpty() || answer.isEmpty() || selectedPosition == -1) {
            showToast("Make sure the prompts are filled, also make sure you selected a set to add it to.");
            return false;
        }


        FlashCardSet selectedSet = flashcardSets.get(selectedPosition);
        FlashCard card = new FlashCard(question, answer, selectedSet.incrementCardID());
        selectedSet.addFlashcard(card);
        flashCardPersistence.insertFlashcard(card, selectedSet);
        showToast("New flashcard added to " + selectedSet.getDeckName());
        return true;
    }


    public void deleteFlashCardSet(List<FlashCardSet> allSets, FlashCardSet cardSet) {

        if (cardSet != null) {
            allSets.remove(cardSet);
            flashCardPersistence.removeCardSet(cardSet);
        }
    }

    public void deleteFlashCard(FlashCardSet cardSet, FlashCard card) {
       cardSet.removeFlashcard(card);
       flashCardPersistence.deleteFlashCard(cardSet, card); // for database
    }

    public void renameDeck(FlashCardSet cardSet, String newDeckName) {
        if (cardSet != null && !newDeckName.isEmpty()) {
            cardSet.editDeckName(newDeckName);
            flashCardPersistence.updateSetName(cardSet, newDeckName);
        }
    }

    private void showToast(String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    public void editFlashCard(FlashCardSet set,FlashCard card, String question, String answer){
        card.setQuestion(question);
        card.setAnswer(answer);
        flashCardPersistence.updateFlashCard(set,card,question,answer);//update in db
    }


}
