package comp3350.examit.objects;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Mocktest extends StudyMaterial {

    private final List<MockQuestion> mockQuestionList;
    private final String testName;
    private double testResult;
    private final String testID;

    public Mocktest(String testName, String owner) {
        super();

        this.testID = UUID.randomUUID().toString();
        this.mockQuestionList = new ArrayList<>();
        this.testName = testName;
        this.testResult = -1.00;
        this.setOwner(owner);

        setSuperVariables();
    }


    public Mocktest(String SID, String owner, int type, String name, double testResult) {
        //force users to name deck
        super(SID, owner, name, type);

        this.testID = UUID.randomUUID().toString();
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

    public void removeQuestion(MockQuestion q) {
        this.mockQuestionList.remove(q);
    }

    public String getTestID(){return this.testID;}
    public String getTestName() {
        return this.testName;
    }

    public String getID() {
        return super.getID();
    }

    public BigDecimal getTestResult() {
        return BigDecimal.valueOf(this.testResult);
    }

    public void setTestResult(double result) {
        this.testResult = result;
    }

    public List<MockQuestion> getMocktestQuestions() {

        return this.mockQuestionList;
    }


}
