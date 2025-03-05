package comp3350.examit.persistence.stubs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.TestQuestion;
import comp3350.examit.persistence.MocktestPersistence;

public class MocktestPersistenceStub implements MocktestPersistence {
    List<Mocktest> mocktestList;

    public MocktestPersistenceStub(){

        this.mocktestList = new ArrayList<>();
        List<TestQuestion> x = new ArrayList<>();
        x.add(new TestQuestion("test","naw"));

        Mocktest one = new Mocktest(x, "first test");


        this.mocktestList.add(one);
    }
    @Override
    public List<Mocktest> getMocktestList() {
        return Collections.unmodifiableList(this.mocktestList);
    }
    @Override
    public void insertMockTest(Mocktest test) {
    mocktestList.add(test);
    }

    public void insertTestQuestion(TestQuestion q, Mocktest test){
        test.addTestquestion(q);
    }
    public void insertFlashcardToTest(FlashCard f, Mocktest test){
        test.addFlashcardtoTest(f);
    }
    @Override
    public boolean isTestNameValid(String name) {


            boolean result = true;
            int index = 0;

            while (index < mocktestList.size()) {
                if (mocktestList.get(index).getTestName().equals(name)) {
                    result = false;
                    index = mocktestList.size() + 1;
                }
                index++;
            }

            return result;
        }



}
