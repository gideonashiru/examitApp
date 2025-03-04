package comp3350.examit.presentation;

import android.app.Activity;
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
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.stubs.FlashCardPersistenceStub;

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
        flashcards = new FlashCardPersistenceStub();

        flashcardSets = flashcards.getFlashCardsSets();

        // Set up the list adapter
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
        flashcardSetList.setAdapter(flashCardSetArrayAdapter);
        flashcardSetList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        // Handle new set creation
        btnCreateFlashcardSet.setOnClickListener(v -> {
            // Simulating adding a new set
            flashcardSets.add(new FlashCardSet("need to change"));
            flashCardSetArrayAdapter.notifyDataSetChanged();
        });

        // Handle saving flashcard
        btnSaveFlashcard.setOnClickListener(v -> saveFlashcard());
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
        Toast.makeText(this, "Flashcard added to " + selectedSet.getDeckName(), Toast.LENGTH_SHORT).show();

//        Return data to the previous activity if needed
//        Intent resultIntent = new Intent();
//        resultIntent.putExtra("question", question);
//        resultIntent.putExtra("answer", answer);
//        resultIntent.putExtra("setName", selectedSet);
//        setResult(RESULT_OK, resultIntent);
        finish();
    }
}
