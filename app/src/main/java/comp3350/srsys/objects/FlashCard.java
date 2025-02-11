package comp3350.srsys.objects;


import androidx.annotation.NonNull;

public class FlashCard {

    private String question;
    private String answer;
    //private final String topic;

    public FlashCard(String question, String answer) {
        this.question = question;
        this.answer = answer;
        //this.topic = topic;

    }

    // getters
    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

//    public String getTopic() {
//        return topic;
//    }

    // setters
    public void EditQuestion(String question) {
        this.question = question;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @NonNull
    public String toString() {
        return "Flashcard [question= " + question + ", answer = " + answer + "]";
    }

    protected boolean validateCard(){
        return this.question != null && this.answer != null;
    }

    protected void addToDatabase(){
        //add card to current deck
        //.add(this);
    }

}
