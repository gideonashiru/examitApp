package comp3350.examit.objects;

public class MockQuestion {

    private final String question;
    private final String answer;
    private String userAnswer;
    private int questionId ;

    public MockQuestion(String question, String answer, int id) {

        this.question = question;
        this.answer = answer;
        this.userAnswer = "";
        this.questionId = id;
    }

    public void setUserAnswer(String input) {
        this.userAnswer = input;
    }

    public String getUserAnswer() {
        return this.userAnswer;
    }
    public boolean checkAnswer() {
        return this.userAnswer.equals(this.answer);
    }

    public void resetUserAnswer() {
        this.userAnswer = "";
    }

    public String getQuestion() {
        return this.question;
    }

    public String getAnswer() {
        return this.answer;
    }
    public void setQuestionId(int id){
       this.questionId = questionId;
    }
    public int getQuestionId(){return this.questionId;}

}
