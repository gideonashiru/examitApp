package comp3350.examit.business;

import android.annotation.SuppressLint;
import android.content.Context;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.MockQuestion;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.MocktestPersistence;
import comp3350.examit.utilities.SMAccess;
import comp3350.examit.utilities.UserXPManager;

public class MockTestManager {
    private final MocktestPersistence mocktestPersistence;
    private int questionId = 0;

    public MockTestManager(Context context, MocktestPersistence mp) {
        this.mocktestPersistence = mp;//can change this from db to stub
    }

    public void addMocktest(Mocktest test){
        mocktestPersistence.insertMockTest(test);
        
        // Award XP for creating the mock test using the centralized manager
        UserXPManager.awardXPForCreatingMaterial(test);
        
        questionId = 0;
    }
    public List<Mocktest> getCurrentUserMocktests(String currUserID) {
        return mocktestPersistence.getMocktestList(currUserID);
    }

    public List<MockQuestion> getMocktestQuestions(Mocktest test) {
        return Collections.unmodifiableList(test.getMocktestQuestions());
    }

    public boolean isTestNameValid(String name, String currUser) {
        List<Mocktest> mocktestList = mocktestPersistence.getMocktestList(currUser);
        boolean result = true;

        for (int i = 0; i < mocktestList.size(); i++) {
            if (mocktestList.get(i).getTestName().equals(name)) {
                result = false;
                i= mocktestList.size() ;
            }
        }

        return result;
    }
    public void addCardtoTest(Mocktest test, FlashCard card) {
        List<MockQuestion> mockQuestionList = test.getMocktestQuestions();
        mockQuestionList.add(new MockQuestion(card.getQuestion(), card.getAnswer(), questionId ));
        questionId++;
    }

    public Mocktest createNewMocktest(String testName,String tag, String currentUser){

        Mocktest mocktest = new Mocktest(testName, currentUser);

        // if tag string isn't empty, create and add it
        if (!tag.isEmpty()) {
            Tag newTag = new Tag(mocktest.getID(), tag);
            mocktest.addTag(newTag);
        }
        SMAccess.addTags(mocktest, tag);
        return mocktest;
    }

    public void deleteMockTest(Mocktest test, List<Mocktest> listOfTests){
        mocktestPersistence.deleteMockTest(test);//delete in db
        listOfTests.remove(test);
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

    @SuppressLint("DefaultLocale")
    public void calculateTestResult(Mocktest test, int score, int total) {
        double res = -1;

        if(total != 0) {
            res = ((double) score / total) * 100;
            res = Double.parseDouble(String.format("%.2f", res)); // Round to 2 decimal places
        }

        test.setTestResult(res);
        mocktestPersistence.updateTestResult(test); //specific method for DB implementation (saves test result in db)
    }


    // Mocktest needs a minimum of 4 mock questions to be added to it so this method works well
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
