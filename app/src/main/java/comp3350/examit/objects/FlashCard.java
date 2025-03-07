package comp3350.examit.objects;


import androidx.annotation.NonNull;

public class FlashCard {

    private String question;
    private String answer;


    public FlashCard(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }


    // getters
    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    // setters
    public void EditQuestion(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @NonNull
    public String toString() {
        return "Flashcard [question= " + question + ", answer = " + answer + "]";
    }


}
