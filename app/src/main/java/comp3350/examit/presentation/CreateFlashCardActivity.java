package comp3350.examit.presentation;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.business.FlashCardManager;
import comp3350.examit.business.FlashCardSet;

public class CreateFlashCardActivity extends AppCompatActivity {

    private EditText questionInput, answerInput;
    private ListView flashcardSetList;
    private List<FlashCardSet> flashcardSets;
    private FlashCardManager flashCardManager;
    private ArrayAdapter<FlashCardSet> flashCardSetArrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_flashcard);

        // Initialize UI elements
        questionInput = findViewById(R.id.editQuestion);
        answerInput = findViewById(R.id.editAnswer);
        flashcardSetList = findViewById(R.id.listFlashcardSets);
        Button btnCreateFlashcardSet = findViewById(R.id.btnCreateSet);
        Button btnSaveFlashcard = findViewById(R.id.btnSaveFlashcard);

        // Initialize FlashCardManager
        flashCardManager = new FlashCardManager(this, Services.getFlashCardDBPersistence());
        flashcardSets = flashCardManager.getCurrentUserFlashCardSets(Services.getCurrentUser().getUserId() );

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

        // Display flashcard sets
        flashcardSetList.setAdapter(flashCardSetArrayAdapter);
        flashcardSetList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        // Event listeners
        btnCreateFlashcardSet.setOnClickListener(v -> showCreateFlashcardSetDialog());
        btnSaveFlashcard.setOnClickListener(v -> saveFlashcard());
    }

    private void showCreateFlashcardSetDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter a name for the flashcard set and an optional #tag:");

        // Create a LinearLayout to hold both input fields
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        // Flashcard set name input
        final EditText inputName = new EditText(this);
        inputName.setHint("Flashcard Set Name");
        layout.addView(inputName);

        // Flashcard set tag input
        final EditText inputTag = new EditText(this);
        inputTag.setHint("#Tag (Optional)");
        layout.addView(inputTag);

        builder.setView(layout);

        builder.setPositiveButton("OK", (dialog, which) -> {
            String newSetName = inputName.getText().toString().trim();
            String newInputTag = inputTag.getText().toString().trim();

            if (!newSetName.isEmpty() && flashCardManager.isSetNameValid(newSetName, Services.getCurrentUser().getUserId())) {
                flashCardManager.createFlashcardSet(flashcardSets, newSetName, newInputTag, Services.getCurrentUser().getUserId());
                flashCardSetArrayAdapter.notifyDataSetChanged();
            } else {
                showError("Flashcard Error", "You already have a flashcard named '" + newSetName + "', please choose another name!", true);
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }


    //Creates a flashcard and save it here
    private void saveFlashcard() {
        String question = questionInput.getText().toString().trim();
        String answer = answerInput.getText().toString().trim();
        int selectedPosition = flashcardSetList.getCheckedItemPosition();

        if (flashCardManager.saveFlashcard(question, answer, selectedPosition, flashcardSets)) {
            questionInput.setText("");
            answerInput.setText("");
        }

    }

    private void showError(String title, String message, boolean exitOnDismiss) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> {
                    if (exitOnDismiss) onBackPressed();
                })
                .setCancelable(false)
                .show();
    }
}
