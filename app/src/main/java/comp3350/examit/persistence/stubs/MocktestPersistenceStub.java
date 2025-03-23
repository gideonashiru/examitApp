package comp3350.examit.persistence.stubs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.application.Services;
import comp3350.examit.business.FlashCardManager;
import comp3350.examit.business.MockTestManager;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.MockQuestion;
import comp3350.examit.persistence.MocktestPersistence;

public class MocktestPersistenceStub implements MocktestPersistence {
    List<Mocktest> mocktestList;

    public MocktestPersistenceStub() {

        int id = 0;
        this.mocktestList = new ArrayList<>();


        Mocktest countryCapitalTest = new Mocktest("Country and Capital Test", "f7e36138-66f7-453a-8913-0f3ff4e23a04");
        countryCapitalTest.addTestQuestion(new MockQuestion("What is the capital of France?", "Paris", id));

        id++;
        countryCapitalTest.addTestQuestion(new MockQuestion("What is the capital of Japan?", "Tokyo", id));

        id++;
        countryCapitalTest.addTestQuestion(new MockQuestion("What is the capital of Canada?", "Ottawa", id));


        id++;
        countryCapitalTest.addTestQuestion(new MockQuestion("What is the capital of Australia?", "Canberra", id));

        id++;
        countryCapitalTest.addTestQuestion(new MockQuestion("What is the capital of Brazil?", "Brasília", id));
        id++;

        Mocktest mathTest = new Mocktest("Simple Math Test", "f7e36138-66f7-453a-8913-0f3ff4e23a04");
        id = 0;

        mathTest.addTestQuestion(new MockQuestion("What is 5 + 3?", "8", id));
        id++;
        mathTest.addTestQuestion(new MockQuestion("What is 12 - 4?", "8", id));
        id++;
        mathTest.addTestQuestion(new MockQuestion("What is 6 * 7?", "42", id));
        id++;
        mathTest.addTestQuestion(new MockQuestion("What is 81 / 9?", "9", id));
        id++;
        mathTest.addTestQuestion(new MockQuestion("What is the square root of 64?", "8", id));


        this.mocktestList.add(countryCapitalTest);
        this.mocktestList.add(mathTest);
    }

    public Mocktest getMocktestById(String materialId) {
        return null;
    }

    @Override
    public Mocktest getMocktestById(String materialId) {
        return null;
    }

    @Override
    public List<Mocktest> getMocktestList() {
        return Collections.unmodifiableList(this.mocktestList);
    }

    @Override
    public void deleteMockTest(Mocktest test) {
        mocktestList.remove(test);
    }

    @Override
    public void insertMockTest(Mocktest test) {
        mocktestList.add(test);
    }

    @Override
    public void updateTestResult(Mocktest test) {
        //specific method for DB implementation
    }

    public void insertTestQuestion(MockQuestion q, Mocktest test) {
        test.addTestQuestion(q);
    }

    public void insertFlashcardToTest(FlashCard f, Mocktest test) {
    //do nothing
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
