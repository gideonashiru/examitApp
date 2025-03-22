package comp3350.examit.objects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Mocktest extends StudyMaterial {

    private final List<MockQuestion> mockQuestionList;
    private final String testName;
    private double testResult;
    private final String testUniqueID;

    public Mocktest(String testName, String owner) {
        super();

        this.testUniqueID = UUID.randomUUID().toString();
        this.mockQuestionList = new ArrayList<>();
        this.testName = testName;
        this.testResult = -1;
        this.setOwner(owner);

        setSuperVariables();
    }

    public Mocktest(String SID, String owner, int type, String name, double testResult) {
        //force users to name deck
        super(SID, owner, name, type);

        this.testUniqueID = UUID.randomUUID().toString();
        this.mockQuestionList = new ArrayList<>();
        this.testName = name;
        this.testResult = testResult;
    }

    private void setSuperVariables() {
        this.setTitle(this.testName);
        this.setType(3);
    }

    public void addTestQuestion(MockQuestion question) {
        this.mockQuestionList.add(question);
    }

//    public void addflashcardtotest(FlashCard card) {
//        this.mockQuestionList.add(new MockQuestion(card.getQuestion(), card.getAnswer()));
//    }

    public void removeQuestion(MockQuestion q) {
        this.mockQuestionList.remove(q);
    }

    public String getTestUniqueID(){return this.testUniqueID;}
    public String getTestName() {
        return this.testName;
    }

    public String getID() {
        return super.getID();
    }

    public double getTestResult() {
        return this.testResult;
    }

    public void setTestResult(double result) {
        this.testResult = result;
    }

    public List<MockQuestion> getMocktestQuestions() {
        return this.mockQuestionList;
    }


}
