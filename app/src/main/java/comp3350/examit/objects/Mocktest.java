package comp3350.examit.objects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mocktest extends StudyMaterial {

    private final List<TestQuestion> testQuestionList;
    private final String testName;

    private double testResult;


    public Mocktest(List<TestQuestion> questionsAndAnswers, String testName) {

        this.testQuestionList = questionsAndAnswers;
        this.testName = testName;
        this.testResult = -1;
    }

    public Mocktest(String testName) {
        this.testQuestionList = new ArrayList<>();
        this.testName = testName;
        this.testResult = -1;
    }
    public Mocktest(String SID ,String Username ,int type ,String testName) {

        //force users to name deck
        super(SID,Username,Username,type);
        this.testQuestionList = new ArrayList<>();
        this.testName = testName;
        this.testResult = -1;
    }

    public void addTestquestion(TestQuestion question) {
        this.testQuestionList.add(question);
    }

    public void addFlashcardtoTest(FlashCard card) {
        this.testQuestionList.add(new TestQuestion(card.getQuestion(), card.getAnswer()));
    }

    public void removeQuestion(TestQuestion q) {
        this.testQuestionList.remove(q);
    }

    public String getTestName() {
        return this.testName;
    }

    public double getTestResult() {
        return this.testResult;
    }

    public int gradeQuestions(List<TestQuestion> test) {
        int score = 0;

        for (int i = 0; i < test.size(); i++) {
            if (test.get(i).checkAnswer()) {
                score++;
            }

            test.get(i).resetUserAnswer();
        }
        return score;
    }

    public List<TestQuestion> getMocktestQuestions() {
        return Collections.unmodifiableList(this.testQuestionList);
    }

    public double calculateTestResult(int score, int total) {

        if (total == 0)
            throw new IllegalArgumentException("Total cannot be zero");


        this.testResult = ((double) score / total) * 100;
        return testResult;
    }
    public List<String> getSubstituteAnswers(int pos){
        List <String>  answers = new ArrayList<>();

        Collections.shuffle(this.testQuestionList);
        int i  = 0;
        String correctAnswer = this.testQuestionList.get(pos).getAnswer();

        while (answers.size() < 3) {
            if(!this.testQuestionList.get(i).getAnswer().equals(correctAnswer))
                answers.add(this.testQuestionList.get(i).getAnswer() );

            i++;
        }
        //Add the correct answer at the end
        answers.add(correctAnswer);
        Collections.shuffle(answers);

        return answers;
    }

}
