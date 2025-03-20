package comp3350.examit.business;

import android.content.Context;
import android.widget.Toast;

import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.application.Services;

public class FlashCardManager {
    private final FlashCardPersistence allFlashcards;
    private final Context context;

    public FlashCardManager(Context context) {
        this.context = context;
        this.allFlashcards = Services.getFlashCardPersistence();
    }

    public List<FlashCardSet> getFlashCardSets() {
        return allFlashcards.getFlashCardSets();
    }

    //for activity create flashcard activity
    public boolean createFlashcardSet(String newCardsetName) {
        if (newCardsetName.isEmpty()) {
            showToast("Card set name cannot be empty!");
            return false;
        }

        if (allFlashcards.isSetNameValid(newCardsetName)) {
            allFlashcards.insertCardSet(new FlashCardSet(newCardsetName));
            showToast("Your flashcard '" + newCardsetName + "' is created!");
            return true;
        } else {
            showToast("You already have a flashcard named '" + newCardsetName + "', please choose another name!");
            return false;
        }
    }

    public boolean saveFlashcard(String question, String answer, int selectedPosition, List<FlashCardSet> flashcardSets) {
        if (question.isEmpty() || answer.isEmpty() || selectedPosition == -1) {
            showToast("Make sure the prompts are filled, also make sure you selected a set to add it to.");
            return false;
        }

        FlashCardSet selectedSet = flashcardSets.get(selectedPosition);
        // CHECK THE ADDITION OF setID to the constructor call here
        String setID = selectedSet.getID();
        allFlashcards.insertFlashcard(new FlashCard(setID, question, answer), selectedSet);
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

    public void editFlashCard(FlashCard card, String newQuestion, String newAnswer) {
            card.EditQuestion(newQuestion, newAnswer);
    }

    public void renameDeck(FlashCardSet cardSet, String newDeckName) {
        if (cardSet != null && !newDeckName.isEmpty()) {
            cardSet.editDeckName(newDeckName);
        }
    }

    private void showToast(String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }
}
