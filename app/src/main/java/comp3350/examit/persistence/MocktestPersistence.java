package comp3350.examit.persistence;

import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.MockQuestion;

public interface MocktestPersistence {
    Mocktest getMocktestById(String materialId);
    List<Mocktest> getMocktestList(String currUserID);

    void deleteMockTest(Mocktest test);

    public void insertMockTest(Mocktest test);
    public void updateTestResult(Mocktest test);
    public boolean isTestNameValid(String name);
    public void insertTestQuestion(MockQuestion q, Mocktest test);
    public void insertFlashcardToTest(FlashCard f, Mocktest test);

}
