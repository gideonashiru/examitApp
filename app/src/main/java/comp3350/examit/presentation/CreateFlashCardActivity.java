package comp3350.examit.presentation;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import java.util.List;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.objects.FlashCardSet;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.persistence.FlashCardPersistence;

public class CreateFlashCardActivity extends Activity {

    private EditText questionInput, answerInput;
    private ListView flashcardSetList;
    private Button btnCreateFlashcardSet, btnSaveFlashcard;
    private List<FlashCardSet> flashcardSets;
    private FlashCardPersistence flashcards;
    private ArrayAdapter<FlashCardSet> flashCardSetArrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_flashcard);

        // Initialize the elements
        questionInput = findViewById(R.id.editQuestion);
        answerInput = findViewById(R.id.editAnswer);
        flashcardSetList = findViewById(R.id.listFlashcardSets);
        btnCreateFlashcardSet = findViewById(R.id.btnCreateSet);
        btnSaveFlashcard = findViewById(R.id.btnSaveFlashcard);

        // Gets the list of card sets
        flashcards = Services.getFlashCardPersistence();
        flashcardSets = flashcards.getFlashCardsSets();

        // Set up the list adapter and displays all the card sets the user has
        flashCardSetArrayAdapter = new ArrayAdapter<FlashCardSet>(this, android.R.layout.simple_list_item_single_choice, android.R.id.text1, flashcardSets) {
            @NonNull
            @Override

            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                View view = super.getView(position, convertView, parent);

                TextView text1 = view.findViewById(android.R.id.text1);
                text1.setText(flashcardSets.get(position).getDeckName());

                return view;
            }
        };

        //Actual display here
        flashcardSetList.setAdapter(flashCardSetArrayAdapter);
        flashcardSetList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        // Handle new set creation
        btnCreateFlashcardSet.setOnClickListener(v -> {
            createFlashcardSet();
            //flashCardSetArrayAdapter.notifyDataSetChanged();
        });
        // Handle saving flashcard
        btnSaveFlashcard.setOnClickListener(v -> saveFlashcard());
    }

    private void createFlashcardSet() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Please, enter a name for the flashcard set you want to make");

        final EditText input = new EditText(this);
        builder.setView(input);

        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String newCardsetName = input.getText().toString().trim();

                if (!newCardsetName.isEmpty()) {

                    if (flashcards.isSetNameValid(newCardsetName)) {

                        flashcards.insertCardSet(new FlashCardSet(newCardsetName));
                        flashcardSets = flashcards.getFlashCardsSets();
                        flashCardSetArrayAdapter.notifyDataSetChanged();

                        Toast.makeText(CreateFlashCardActivity.this, "Your flashcard '" + newCardsetName + "' is created!", Toast.LENGTH_LONG).show();

                    } else {
                        Toast.makeText(CreateFlashCardActivity.this, "You already have a flashcard named '" + newCardsetName + "', please choose another name!", Toast.LENGTH_LONG).show();
                    }

                } else {
                    Toast.makeText(CreateFlashCardActivity.this, "No input provided.", Toast.LENGTH_LONG).show();
                }
            }
        });

        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        builder.show();


//        flashcardSets = flashcards.getFlashCardsSets();
//        flashCardSetArrayAdapter.notifyDataSetChanged();
    }

    private void saveFlashcard() {
        String question = questionInput.getText().toString().trim();
        String answer = answerInput.getText().toString().trim();
        int selectedPosition = flashcardSetList.getCheckedItemPosition();

        if (question.isEmpty() || answer.isEmpty() || selectedPosition == ListView.INVALID_POSITION) {
            Toast.makeText(this, "Make sure the Question and Answer prompts are properly filled.", Toast.LENGTH_SHORT).show();
            return;
        }

        FlashCardSet selectedSet = flashcardSets.get(selectedPosition);

        // Simulate saving the flashcard (Ideally, this should be saved in database or persistence layer)
        FlashCard newFlashcard = new FlashCard(question, answer);
        flashcards.insertFlashcard(newFlashcard, selectedSet);
        Toast.makeText(this, "New flashcard added to " + selectedSet.getDeckName(), Toast.LENGTH_SHORT).show();

        //clear edit views
        questionInput.setText("");
        answerInput.setText("");

//        Return data to the previous activity if needed
//        Intent resultIntent = new Intent();
//        resultIntent.putExtra("question", question);
//        resultIntent.putExtra("answer", answer);
//        resultIntent.putExtra("setName", selectedSet);
//        setResult(RESULT_OK, resultIntent);
//        finish();

        //HOW TO COLLECT THE RESULT/INTENT
//        @Override
//        protected void onActivityResult(int requestCode, int resultCode, Intent data) {
//            super.onActivityResult(requestCode, resultCode, data);
//
//            if (requestCode == YOUR_REQUEST_CODE && resultCode == RESULT_OK) {
//                String question = data.getStringExtra("question");
//                String answer = data.getStringExtra("answer");
//                String setName = data.getStringExtra("setName");
//
//                // Now you can use these values!
//            }
//        }

    }


}
