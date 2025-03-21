package comp3350.examit.persistence.stubs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.MockQuestion;
import comp3350.examit.persistence.MocktestPersistence;

public class MocktestPersistenceStub implements MocktestPersistence {
    List<Mocktest> mocktestList;

    public MocktestPersistenceStub() {

        this.mocktestList = new ArrayList<>();

        List<MockQuestion> countryCapitalQuestions = new ArrayList<>();

        countryCapitalQuestions.add(new MockQuestion("What is the capital of France?", "Paris"));
        countryCapitalQuestions.add(new MockQuestion("What is the capital of Japan?", "Tokyo"));
        countryCapitalQuestions.add(new MockQuestion("What is the capital of Canada?", "Ottawa"));
        countryCapitalQuestions.add(new MockQuestion("What is the capital of Australia?", "Canberra"));
        countryCapitalQuestions.add(new MockQuestion("What is the capital of Brazil?", "Brasília"));

        Mocktest countryCapitalTest = new Mocktest(countryCapitalQuestions, "Country and Capital Test");

        List<MockQuestion> mathQuestions = new ArrayList<>();

        mathQuestions.add(new MockQuestion("What is 5 + 3?", "8"));
        mathQuestions.add(new MockQuestion("What is 12 - 4?", "8"));
        mathQuestions.add(new MockQuestion("What is 6 * 7?", "42"));
        mathQuestions.add(new MockQuestion("What is 81 / 9?", "9"));
        mathQuestions.add(new MockQuestion("What is the square root of 64?", "8"));

        Mocktest mathTest = new Mocktest(mathQuestions, "Simple Math Test");


        this.mocktestList.add(countryCapitalTest);
        this.mocktestList.add(mathTest);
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
    public void insertMockTest(Mocktest test) {
        mocktestList.add(test);
    }

    public void insertTestQuestion(MockQuestion q, Mocktest test) {
        test.addTestQuestion(q);
    }

    public void insertFlashcardToTest(FlashCard f, Mocktest test) {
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
