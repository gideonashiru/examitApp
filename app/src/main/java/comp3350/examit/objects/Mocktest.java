package comp3350.examit.objects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mocktest extends StudyMaterial {

    private final List<MockQuestion> mockQuestionList;
    private final String testName;
    private double testResult;


    public Mocktest(List<MockQuestion> questionsAndAnswers, String testName) {
        super();
        setSuperVariables();
        this.mockQuestionList = questionsAndAnswers;
        this.testName = testName;
        this.testResult = -1;
    }

    public Mocktest(String testName) {
        super();
        setSuperVariables();
        this.mockQuestionList = new ArrayList<>();
        this.testName = testName;
        this.testResult = -1;
    }

    public Mocktest(String SID, String owner, int type, String name, double testResult) {
        //force users to name deck
        super(SID, owner, name, type);
        this.mockQuestionList = new ArrayList<>();
        this.testName = name;
        this.testResult = testResult;
    }

    private void setSuperVariables() {
        this.setTitle(this.testName);
        this.setOwner("stubOwner");
//  temporary      this.setOwner(Services.getCurrentUser().getUserId());
        this.setType(3);
    }

    public void addTestQuestion(MockQuestion question) {
        this.mockQuestionList.add(question);
    }

    public void addflashcardtotest(FlashCard card) {
        this.mockQuestionList.add(new MockQuestion(card.getQuestion(), card.getAnswer()));
    }
    public void removeQuestion(MockQuestion q) {
        this.mockQuestionList.remove(q);
    }
    public String getTestName() {
        return this.testName;
    }

    public String getID() {
        return super.getID();
    }
    public double getTestResult() {
        return this.testResult;
    }
    public void setTestResult(double result){
        this.testResult = result;
    }
    public List<MockQuestion> getMocktestQuestions() {
        return Collections.unmodifiableList(this.mockQuestionList);
    }




}
