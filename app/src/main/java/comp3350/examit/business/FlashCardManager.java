package comp3350.examit.business;

import android.content.Context;
import android.widget.Toast;

import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.application.Services;
import comp3350.examit.persistence.stubs.MocktestPersistenceStub;

public class FlashCardManager {
    private final FlashCardPersistence allFlashcards;
    private final Context context ;

    public FlashCardManager(Context context) {
        this.context = context;
        this.allFlashcards = Services.getFlashCardPersistence();
    }


    public FlashCardSet createNewCardSet(String setName){
        return new FlashCardSet(setName, Services.getCurrentUser().getUserId() );
    }

    public List<FlashCardSet> getFlashCardSets() {
        return allFlashcards.getFlashCardSets();
    }

    //for activity create flashcard activity
    public boolean createFlashcardSet(String newSetName) {

        boolean result = false;

        if (newSetName.isEmpty()) {
            showToast("Card set name cannot be empty!");
        } else if (allFlashcards.isSetNameValid(newSetName)) {

            allFlashcards.insertCardSet(createNewCardSet(newSetName));
            showToast("Your flashcard '" + newSetName + "' is created!");
            result = true;

        } else {
            showToast("You already have a flashcard named '" + newSetName + "', please choose another name!");
        }

     return result;
    }

    public boolean saveFlashcard(String question, String answer, int selectedPosition, List<FlashCardSet> flashcardSets) {
        if (question.isEmpty() || answer.isEmpty() || selectedPosition == -1) {
            showToast("Make sure the prompts are filled, also make sure you selected a set to add it to.");
            return false;
        }

        FlashCardSet selectedSet = flashcardSets.get(selectedPosition);
        allFlashcards.insertFlashcard(new FlashCard(question, answer), selectedSet);
        showToast("New flashcard added to " + selectedSet.getDeckName());
        return true;
    }

    //for activity flashcard activity
    public void deleteFlashCardSet(FlashCardSet cardSet) {
        if (cardSet != null) {
            allFlashcards.removeCardSet(cardSet);
        }
    }

    public void deleteFlashCard(FlashCardSet cardSet, FlashCard card) {
            cardSet.removeFlashcard(card);
    }

    public void renameDeck(FlashCardSet cardSet, String newDeckName) {
        if (cardSet != null && !newDeckName.isEmpty()) {
            cardSet.editDeckName(newDeckName);
        }
    }

    private void showToast(String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    public void editFlashCard(FlashCard card, String question, String answer){
        card.setQuestion(question);
        card.setAnswer(answer);
    }

}
