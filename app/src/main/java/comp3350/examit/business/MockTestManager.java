package comp3350.examit.business;

import android.content.Context;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.application.Services;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.MockQuestion;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.persistence.MocktestPersistence;

public class MockTestManager {
    private final MocktestPersistence allMocktests;
    private final Context context;
    private int questionId = 0;


    public MockTestManager(Context context) {
        this.allMocktests = Services.getMocktestPersistence(); //can change this from db to stub
        this.context = context;
    }

    public void saveMocktest(Mocktest test){
        allMocktests.insertMockTest(test);
        questionId = 0;
    }
    public List<Mocktest> getMocktests() {
        return allMocktests.getMocktestList();
    }

    //write method to delete a mocktest?

    public List<MockQuestion> getMocktestQuestions(Mocktest test) {
        return test.getMocktestQuestions();
    }

    public boolean isTestNameValid(String name) {
        List<Mocktest> mocktestList = allMocktests.getMocktestList();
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
    public void addCardtoTest(Mocktest test, FlashCard card) {
        List<MockQuestion> mockQuestionList = test.getMocktestQuestions();
        mockQuestionList.add(new MockQuestion(card.getQuestion(), card.getAnswer(), questionId ));
        questionId++;
    }

    public Mocktest createNewMocktest(String testName){
        return new Mocktest(testName, Services.getCurrentUser().getUserId() );
    }

    public int gradeQuestions(List<MockQuestion> test) {
        int score = 0;
        for (int i = 0; i < test.size(); i++) {
            if (test.get(i).checkAnswer()) {
                score++;
            }
            test.get(i).resetUserAnswer();
        }
        return score;
    }

    public void calculateTestResult(Mocktest test, int score, int total) {

        if (total == 0) throw new IllegalArgumentException("Total cannot be zero");

        double res = ((double) score / total) * 100;
        test.setTestResult(res);
    }


    public List<String> getSubstituteAnswers(Mocktest mt, int pos) {

        List<MockQuestion> mockQuestionList = mt.getMocktestQuestions();

        MockQuestion currentQuestion = mockQuestionList.get(pos);
        String correctAnswer = currentQuestion.getAnswer();

        List<String> answers = new ArrayList<>(3);
        List<MockQuestion> temp = new ArrayList<>();

        for (MockQuestion object : mockQuestionList) {
            if (object != currentQuestion) temp.add( cloneMockQuestion(object) );
        }

        Collections.shuffle(temp);
        // Add only the first 3 answers from the shuffled list
        for (int i = 0; i < 3 && i < temp.size(); i++) {
            answers.add(temp.get(i).getAnswer());
        }

        //Add the correct answer at the end
        answers.add(correctAnswer);
        Collections.shuffle(answers);

        return answers;
    }

    private MockQuestion cloneMockQuestion(MockQuestion original) {
        MockQuestion copy = new MockQuestion(original.getQuestion() ,original.getAnswer(), original.getQuestionId() );
        copy.setUserAnswer(original.getUserAnswer());

        return copy;
    }
}
