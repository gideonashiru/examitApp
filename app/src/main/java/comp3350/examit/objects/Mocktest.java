package comp3350.examit.objects;

import java.util.ArrayList;
import java.util.List;

public class Mocktest extends StudyMaterial {

    private List<TestQuestion> questionsAndAnswersList;
    private String testName;

    public Mocktest( List<TestQuestion> questionsAndAnswers, String testName){

        this.questionsAndAnswersList = questionsAndAnswers;
        this.testName=testName;
    }
    public Mocktest(){
        this.questionsAndAnswersList = new ArrayList<>();
    }

    public void addTestquestion(TestQuestion question){
        this.questionsAndAnswersList.add(question);
    }
    public void addFlashcardtoTest(FlashCard card){
        this.questionsAndAnswersList.add(new TestQuestion(card.getQuestion(),card.getAnswer()));
    }
    public void removeQuestion(TestQuestion q){
        this.questionsAndAnswersList.remove(q);
    }
    public String getTestName(){
        return this.testName;
    }





}
