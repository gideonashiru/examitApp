package comp3350.examit.objects;


import androidx.annotation.NonNull;

public class FlashCard {

    private String question;
    private String answer;
    private int cardID;


    public FlashCard(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public FlashCard(String question, String answer, int id) {
        this.question = question;
        this.answer = answer;
        this.cardID = id;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }
    public int getCardID(){return cardID;}

    public void setQuestion(String question) {  this.question = question;   }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

}
