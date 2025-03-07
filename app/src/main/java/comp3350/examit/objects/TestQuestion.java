package comp3350.examit.objects;

public class TestQuestion {

    private String question;
    private String answer;
    private String userAnswer;

    public TestQuestion(String question, String answer){
        this.question = question;
        this.answer = answer;
        this.userAnswer = "";
    }
    public void setUserAnswer(String input){
        this.userAnswer = input;
    }
    public boolean checkAnswer(){
        return this.userAnswer.equals(this.answer);
    }
    public void resetUserAnswer(){this.userAnswer = "";}
    public String getQuestion(){return this.question;}
    public String getAnswer(){return this.answer;}


}
