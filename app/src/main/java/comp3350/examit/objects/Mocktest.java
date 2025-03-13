package comp3350.examit.objects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mocktest extends StudyMaterial {

    private final List<MockQuestion> mockQuestionList;
    private final String testName;

    private double testResult;


    public Mocktest(List<MockQuestion> questionsAndAnswers, String testName) {

        this.mockQuestionList = questionsAndAnswers;
        this.testName = testName;
        this.testResult = -1;
    }

    public Mocktest(String testName) {
        this.mockQuestionList = new ArrayList<>();
        this.testName = testName;
        this.testResult = -1;
    }
    public Mocktest(String SID ,String Username ,int type ,String testName) {

        //force users to name deck
        super(SID,Username,Username,type);
        this.mockQuestionList = new ArrayList<>();
        this.testName = testName;
        this.testResult = -1;
    }

    public void addTestquestion(MockQuestion question) {
        this.mockQuestionList.add(question);
    }

    public void addFlashcardtoTest(FlashCard card) {
        this.mockQuestionList.add(new MockQuestion(card.getQuestion(), card.getAnswer()));
    }

    public void removeQuestion(MockQuestion q) {
        this.mockQuestionList.remove(q);
    }

    public String getTestName() {
        return this.testName;
    }

    public double getTestResult() {
        return this.testResult;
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

    public List<MockQuestion> getMocktestQuestions() {
        return Collections.unmodifiableList(this.mockQuestionList);
    }

    public double calculateTestResult(int score, int total) {

        if (total == 0)
            throw new IllegalArgumentException("Total cannot be zero");


        this.testResult = ((double) score / total) * 100;
        return testResult;
    }
    public List<String> getSubstituteAnswers(int pos){

        MockQuestion currentQuestion = this.mockQuestionList.get(pos);
        String correctAnswer = currentQuestion.getAnswer();

        List <String> answers = new ArrayList<>(3);
        List <MockQuestion> temp = new ArrayList<>();

        for( MockQuestion object : this.mockQuestionList){

            if(object != currentQuestion)
                temp.add(object.cloneMockQuestion());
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

}
