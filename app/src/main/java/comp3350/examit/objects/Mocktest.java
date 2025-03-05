package comp3350.examit.objects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mocktest extends StudyMaterial {

    private List<TestQuestion> testQuestionList;
    private String testName;

    public Mocktest( List<TestQuestion> questionsAndAnswers, String testName){

        this.testQuestionList = questionsAndAnswers;
        this.testName=testName;
    }
    public Mocktest(String testName){
        this.testName = testName;
        this.testQuestionList = new ArrayList<>();
    }

    public void addTestquestion(TestQuestion question){
        this.testQuestionList.add(question);
    }
    public void addFlashcardtoTest(FlashCard card){
        this.testQuestionList.add(new TestQuestion(card.getQuestion(),card.getAnswer()));
    }
    public void removeQuestion(TestQuestion q){
        this.testQuestionList.remove(q);
    }
    public String getTestName(){
        return this.testName;
    }

    public List<TestQuestion> getMocktests() {
        return Collections.unmodifiableList(this.testQuestionList);
    }





}
