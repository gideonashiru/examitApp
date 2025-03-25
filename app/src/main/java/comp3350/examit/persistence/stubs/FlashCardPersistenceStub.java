package comp3350.examit.persistence.stubs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.persistence.FlashCardPersistence;

public class FlashCardPersistenceStub implements FlashCardPersistence {

    private List<FlashCardSet> flashcardSets;

    public FlashCardPersistenceStub(){
        flashcardSets = new ArrayList<>();

        //5 temporary flashcards sets
        FlashCardSet deckOne = new FlashCardSet("123","someone",1,"Set 1");
        FlashCardSet deckTwo = new FlashCardSet("1234","someone",1,"Set 2");
        FlashCardSet deckThree = new FlashCardSet("12345","someone",1,"Set 3");
        FlashCardSet deckFour = new FlashCardSet("123456","someone",1,"Set 4");

        deckOne.addFlashcard(new FlashCard("What is the capital of France?", "Paris"));
        deckOne.addFlashcard(new FlashCard("What is the largest planet in our solar system?", "Jupiter"));
        deckOne.addFlashcard(new FlashCard("Who wrote the play 'Romeo and Juliet'?", "William Shakespeare"));
        deckOne.addFlashcard(new FlashCard("What is the chemical symbol for water?", "H2O"));
        deckOne.addFlashcard(new FlashCard("In what year did the Titanic sink?", "1912"));

        deckTwo.addFlashcard(new FlashCard("What is the square root of 64?", "8"));
        deckTwo.addFlashcard(new FlashCard("Who was the first president of the United States?", "George Washington"));
        deckTwo.addFlashcard(new FlashCard("What is the formula for calculating the area of a circle?", "πr²"));
        deckTwo.addFlashcard(new FlashCard("What is the hardest natural substance on Earth?", "Diamond"));
        deckTwo.addFlashcard(new FlashCard("What is the longest river in the world?", "Nile River"));

        deckThree.addFlashcard(new FlashCard("What is the process by which plants make their food using sunlight?", "Photosynthesis"));
        deckThree.addFlashcard(new FlashCard("What is the largest ocean on Earth?", "Pacific Ocean"));
        deckThree.addFlashcard(new FlashCard("What is the most common element in the Earth's crust?", "Oxygen"));
        deckThree.addFlashcard(new FlashCard("What is the atomic number of carbon?", "6"));
        deckThree.addFlashcard(new FlashCard("In which country was the first modern Olympic Games held?", "Greece (Athens, 1896)"));

        deckFour.addFlashcard(new FlashCard("Who invented the telephone?", "Alexander Graham Bell"));
        deckFour.addFlashcard(new FlashCard("What is the chemical symbol for gold?", "Au"));
        deckFour.addFlashcard(new FlashCard("What is the main ingredient in guacamole?", "Avocado"));
        deckFour.addFlashcard(new FlashCard("What is the smallest country in the world?", "Vatican City"));

        flashcardSets.add(deckOne);
        flashcardSets.add(deckTwo);
        flashcardSets.add(deckThree);
        flashcardSets.add(deckFour);

    }

    public List<FlashCardSet> getFlashCardsSets(){
        return Collections.unmodifiableList(this.flashcardSets);
    }

    @Override
    public List<FlashCardSet> getFlashCardSets() {
        return Collections.emptyList();
    }

    @Override
    public FlashCardSet getFlashCardSetById(String setId) {
        return null;
    }

    public void  insertFlashcard(final FlashCard card, final FlashCardSet cardSet){
        cardSet.addFlashcard(card);

    }
    public void  insertCardSet(final FlashCardSet cardSet){
        flashcardSets.add(cardSet);
    }

    //Checks if the input name, is a name of an already created Flashcard set
    public boolean isSetNameValid(String name) {

        boolean result = true;
        int index = 0;

        while (index < flashcardSets.size()) {
            if (flashcardSets.get(index).getDeckName().equals(name)) {
                result = false;
                index = flashcardSets.size() + 1;
            }
            index++;
        }

        return result;
    }

    public void removeCardSet(FlashCardSet cardSet) {
        this.flashcardSets.remove(cardSet);
    }

    @Override
    public void updateSetName(FlashCardSet cardSet, String name) {

    }

    @Override
    public void updateFlashCard(FlashCardSet set, FlashCard flashCard, String q, String a) {

    }

    @Override
    public ArrayList<FlashCard> getList(int setId) {
        return null;
    }

    @Override
    public void deleteFlashCard(FlashCardSet set, FlashCard card) {

    }

    @Override
    public boolean insertFlashCard(FlashCard flashCard, int setId) {
        return false;
    }

    @Override
    public boolean updateFlashCard(FlashCard flashCard, int flashcardId) {
        return false;
    }

    @Override
    public boolean deleteFlashCard(int flashcardId) {
        return false;
    }



}
