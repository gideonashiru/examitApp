package comp3350.examit.business;

import android.content.Context;
import android.widget.Toast;

import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.FlashCardSet;
import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.utilities.SMAccess;
import comp3350.examit.utilities.UserXPManager;

public class FlashCardManager {
    private final FlashCardPersistence flashCardPersistence;
    private final Context context;


    public FlashCardManager(Context context, FlashCardPersistence fp) {
        this.context = context;
        this.flashCardPersistence = fp;
    }

    public List<FlashCardSet> getFlashCardSets(String currUser) {
        return this.flashCardPersistence.getCurrentUserFlashCardSets(currUser);
    }

    public void createFlashcardSet(List<FlashCardSet> sets, String newSetName, String tag, String userID) {

        FlashCardSet newSet = new FlashCardSet(newSetName, userID);

        // if tag string isn't empty, create and add it
//        if (!tag.isEmpty()) { // if tag isn't empty
//            Tag newTag = new Tag(newSet.getID(), tag);
//            newSet.addTag(newTag);
//        }

        SMAccess.addTags(newSet, tag);

        sets.add(newSet); // for current object display
        flashCardPersistence.insertCardSet(newSet); // for db

        UserXPManager.awardXPForCreatingMaterial(newSet);

        showToast("Your flashcard '" + newSetName + "' is created!");
    }

    public boolean isSetNameValid(String name, String currUserID) {
        List<FlashCardSet> allCardSets = getFlashCardSets(currUserID);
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

        boolean result = false;
        if (question.isEmpty() || answer.isEmpty() || selectedPosition == -1) {
            showToast("Make sure the prompts are filled, also make sure you selected a set to add it to.");
        }
        else{
            FlashCardSet selectedSet = flashcardSets.get(selectedPosition);
            FlashCard card = new FlashCard(question, answer, selectedSet.incrementCardID());
            selectedSet.addFlashcard(card);

            flashCardPersistence.insertFlashcard(card, selectedSet);
            showToast("New flashcard added to " + selectedSet.getDeckName());
            result = true;
        }



        return result;
    }


    public void deleteFlashCardSet(List<FlashCardSet> allSets, FlashCardSet cardSet) {
        allSets.remove(cardSet);
        flashCardPersistence.removeCardSet(cardSet);
    }

    public void deleteFlashCard(FlashCardSet cardSet, FlashCard card) {
        flashCardPersistence.deleteFlashCard(cardSet, card); // for database
        cardSet.removeFlashcard(card);
    }

    public void renameDeck(FlashCardSet cardSet, String newDeckName) {
        if (cardSet != null && !newDeckName.isEmpty()) {
            cardSet.editDeckName(newDeckName);
            flashCardPersistence.updateSetName(cardSet, newDeckName);
        }
    }

    public void showToast(String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    public void editFlashCard(FlashCardSet set, FlashCard card, String question, String answer) {
        card.setQuestion(question);
        card.setAnswer(answer);
        flashCardPersistence.updateFlashCard(set, card, question, answer);//update in db
    }


}
