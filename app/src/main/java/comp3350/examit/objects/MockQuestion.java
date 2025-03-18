package comp3350.examit.objects;

public class MockQuestion {

    private final String question;
    private final String answer;
    private String userAnswer;

    public MockQuestion(String question, String answer){
        this.question = question;
        this.answer = answer;
        this.userAnswer = "";
    }

    public MockQuestion(String question, String answer, String userAnswer) {
        this.question = question;
        this.answer = answer;
        this.userAnswer = userAnswer;
    }

    public void setUserAnswer(String input){
        this.userAnswer = input;
    }
    public String getUserAnswer(){return this.userAnswer;}
    public boolean checkAnswer(){
        return this.userAnswer.equals(this.answer);
    }
    protected MockQuestion cloneMockQuestion() {
        return  new MockQuestion(this.question,this.answer, this.userAnswer);
    }

    public void resetUserAnswer(){this.userAnswer = "";}
    public String getQuestion(){return this.question;}
    public String getAnswer(){return this.answer;}


}
