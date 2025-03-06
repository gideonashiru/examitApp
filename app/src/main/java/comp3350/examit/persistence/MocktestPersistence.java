package comp3350.examit.persistence;

import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.TestQuestion;

public interface MocktestPersistence {
    List<Mocktest> getMocktestList();
    public void insertMockTest(Mocktest test);
    public boolean isTestNameValid(String name);
    public void insertTestQuestion(TestQuestion q, Mocktest test);
    public void insertFlashcardToTest(FlashCard f, Mocktest test);
}
