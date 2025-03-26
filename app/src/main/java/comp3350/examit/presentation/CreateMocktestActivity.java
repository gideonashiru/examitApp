package comp3350.examit.presentation;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.business.FlashCardManager;
import comp3350.examit.business.MockTestManager;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.objects.Mocktest;

public class CreateMocktestActivity extends AppCompatActivity {
    private List<FlashCardSet> flashCardSets;
    private ArrayAdapter<FlashCardSet> cardSetArrayAdapter;
    private LinearLayout viewSetsLayout, viewCardsLayout;
    private MockTestManager mocktestManager;
    private Mocktest mocktest;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_mocktest);

        viewSetsLayout = findViewById(R.id.chooseSetLayout);
        viewCardsLayout = findViewById(R.id.viewflashcardLayout);
        viewSetsLayout.setVisibility(View.VISIBLE);
        viewCardsLayout.setVisibility(View.GONE);

        Button btnTestFromSet = findViewById(R.id.btnTurnFcSettoTest);
        Button btnOpenFlashcardSet = findViewById(R.id.btnOpenFlashcardSet);
        Button btnDone = findViewById(R.id.btnDoneCrtgTest);

        mocktestManager = new MockTestManager(this, Services.getMocktestDBPersistence());
        FlashCardManager flashCardManager = new FlashCardManager(this, Services.getFlashCardDBPersistence());
        flashCardSets = flashCardManager.getCurrentUserFlashCardSets(Services.getCurrentUser().getUserId() );


        promptMocktestName();
        setupFlashcardSetList(btnTestFromSet, btnOpenFlashcardSet, btnDone);
    }

    private void promptMocktestName() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter a name for the mock test and an optional #tag:");

        // Create a LinearLayout to hold the inputs
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        // Mock test name input
        final EditText inputName = new EditText(this);
        inputName.setHint("Mock Test Name");
        layout.addView(inputName);

        // Tag input (optional)
        final EditText inputTag = new EditText(this);
        inputTag.setHint("#Tag (Optional)");
        layout.addView(inputTag);

        builder.setView(layout);

        builder.setPositiveButton("OK", (dialog, which) -> {
            String testName = inputName.getText().toString().trim();
            String testTag = inputTag.getText().toString().trim();

            if (!testName.isEmpty() && mocktestManager.isTestNameValid(testName, Services.getCurrentUser().getUserId())) {
                // Create mock test with tag
                mocktest = mocktestManager.createNewMocktest(testName, testTag, Services.getCurrentUser().getUserId());

                Toast.makeText(CreateMocktestActivity.this, "Your mock test '" + testName + "' is created!", Toast.LENGTH_LONG).show();
            } else {
                showError("Mocktest Name Error", "Invalid or duplicate test name.", true);
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> onBackPressed());
        builder.setCancelable(false);
        builder.show();
    }


    private void setupFlashcardSetList(Button btnTestFromSet, Button btnOpenFlashcardSet, Button btnDone) {

        try {
            cardSetArrayAdapter = new ArrayAdapter<FlashCardSet>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, flashCardSets) {
                @NonNull
                @Override
                public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    TextView fcSetName = view.findViewById(android.R.id.text1);
                    fcSetName.setText(flashCardSets.get(position).getDeckName());
                    return view;
                }
            };

            ListView listView = findViewById(R.id.listflashcardsetsforTest);
            listView.setAdapter(cardSetArrayAdapter);
            listView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

            AtomicReference<FlashCardSet> selectedSet = new AtomicReference<>();
            listView.setOnItemClickListener((parent, view, position, id) ->
                    selectedSet.set(flashCardSets.get(position)));

            btnTestFromSet.setOnClickListener(view -> turnSetToTest(selectedSet.get()));
            btnOpenFlashcardSet.setOnClickListener(v -> openCardSet(selectedSet.get()));
            btnDone.setOnClickListener(v -> doneCreatingTest());
        } catch (Exception e) {
            Toast.makeText(this, "Error loading flashcard sets", Toast.LENGTH_SHORT).show();
        }
    }

    private void doneCreatingTest() {
        if (mocktest != null && mocktest.getMocktestQuestions().size() >= 5) {
            mocktestManager.addMocktest(mocktest);
            onBackPressed();
        } else {
            showError("Test Minimum Requirement", "A minimum of 5 flashcards is required.", false);
        }
    }

    private void turnSetToTest(FlashCardSet cardSet) {

        if (cardSet != null) {

            for (int i = 0; i < cardSet.getflashCards().size(); i++) {
                FlashCard card = cardSet.getflashCards().get(i);
                mocktestManager.addCardtoTest( mocktest, card);
            }

            showMessage("Flashcards Added", "All "+ cardSet.getflashCards().size() +" cards in < " + cardSet.getDeckName() + " > were added to the mock test.");
        } else {
            showError("No Set Selected", "Please select a flashcard set.", false);
        }
    }

    private void openCardSet(FlashCardSet cardSet) {

        if (cardSet != null) {

            viewSetsLayout.setVisibility(View.GONE);
            viewCardsLayout.setVisibility(View.VISIBLE);
            Button btnAddCardToTest = findViewById(R.id.addCardsToMocktest);

            List<FlashCard> flashCards = cardSet.getflashCards();
            TextView deckName = findViewById(R.id.cardSetName);
            deckName.setText(cardSet.getDeckName());

            //displays the cards contents in  cardSet in a list
            ArrayAdapter<FlashCard> cardSetAdapter = new ArrayAdapter<FlashCard>(this, android.R.layout.simple_list_item_multiple_choice, flashCards) {
                @NonNull
                @Override
                public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    TextView cardQuestion = view.findViewById(android.R.id.text1);
                    cardQuestion.setText(flashCards.get(position).getQuestion());

                    return view;
                }
            };

            ListView flashcardsList = findViewById(R.id.flashcardsInSet);
            flashcardsList.setAdapter(cardSetAdapter);
            flashcardsList.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);

            btnAddCardToTest.setOnClickListener(v -> {
                SparseBooleanArray checkedItems = flashcardsList.getCheckedItemPositions();
                for (int i = 0; i < flashCards.size(); i++) {
                    if (checkedItems.get(i)) {
                        mocktestManager.addCardtoTest( mocktest, flashCards.get(i) );
                    }
                }
                viewSetsLayout.setVisibility(View.VISIBLE);
                viewCardsLayout.setVisibility(View.GONE);
            });
        } else
            Toast.makeText(this, "Select a flashcard set to open.", Toast.LENGTH_SHORT).show();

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

    private void showMessage(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .setCancelable(true)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        flashCardSets = Services.getFlashCardDBPersistence().getCurrentUserFlashCardSets(Services.getCurrentUser().getUserId() );
        cardSetArrayAdapter.notifyDataSetChanged();
    }

    @Override
    public void onBackPressed() {

        if (viewCardsLayout.getVisibility() == View.VISIBLE) {

            viewCardsLayout.setVisibility(View.GONE);
            viewSetsLayout.setVisibility(View.VISIBLE);
        } else {
            super.onBackPressed();
        }

    }

}
