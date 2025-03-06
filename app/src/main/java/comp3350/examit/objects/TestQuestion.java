package comp3350.examit.objects;

import android.speech.tts.TextToSpeech;

import java.util.List;

public class TestQuestion {

    private String question;
    private String answer;
    private String userAnswer;

    public TestQuestion(String question, String answer){
        this.question = question;
        this.answer = answer;
    }
    public void setUserAnswer(String input){
        this.userAnswer = input;
    }
    public boolean correctAnswer(String answerInput){
        return this.userAnswer.equals(answerInput);
    }

    public String getQuestion(){return this.question;}


}
