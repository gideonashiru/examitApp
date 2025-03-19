package comp3350.examit.presentation;


import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.MocktestPersistence;

public class CreateMocktestActivity extends Activity {


    private List<FlashCardSet> flashCardSets;
    private FlashCardPersistence flashcards;
    private ArrayAdapter<FlashCardSet> cardSetArrayAdapter;
    private LinearLayout viewSetsLayout, viewCardsLayout;
    private MocktestPersistence mocktestsStub;
    private Mocktest mocktest;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_mocktest);

        //layouts
        viewSetsLayout = findViewById(R.id.chooseSetLayout);
        viewCardsLayout = findViewById(R.id.viewflashcardLayout);

        viewSetsLayout.setVisibility(View.VISIBLE);
        viewCardsLayout.setVisibility(View.GONE);

        //initialize elements
        Button btnTestfromSet = findViewById(R.id.btnTurnFcSettoTest);
        Button btnOpenFlashcardSet = findViewById(R.id.btnOpenFlashcardSet);
        Button btnDone = findViewById(R.id.btnDoneCrtgTest);


        //gets user flashcards
        flashcards = Services.getFlashCardPersistence();
        flashCardSets = flashcards.getFlashCardSets();

        //get user mocktests
        mocktestsStub = Services.getMtPersistence();

        //get mock test name from user
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Please, enter a name for the mock test you want to make:");

        final EditText input = new EditText(this);
        builder.setView(input);

        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String newtestName = input.getText().toString().trim();

                if (!newtestName.isEmpty()) {
                    if (mocktestsStub.isTestNameValid(newtestName)) {
                        mocktest = new Mocktest(newtestName);

                        Toast.makeText(CreateMocktestActivity.this, "Your mock test '" + newtestName + "' is created!", Toast.LENGTH_LONG).show();

                    } else {
                        Toast.makeText(CreateMocktestActivity.this, "You already have a mocktest named '" + newtestName + "', please choose another name!", Toast.LENGTH_LONG).show();
                    }
                } else {

                    AlertDialog.Builder builder1 = new AlertDialog.Builder(CreateMocktestActivity.this);
                    builder1.setTitle("Error regarding mock test name")
                            .setMessage("No input was provided.")
                            .setPositiveButton("OK", (dialog1, which1) -> {
                                dialog1.dismiss(); // Dismiss the error dialog first
                                onBackPressed();   // THEN go back only after user acknowledges the error
                            })
                            .setCancelable(false)
                            .show();
                }
            }
        });

        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
                onBackPressed();
            }
        });

        builder.setCancelable(false);
        builder.show();

        //display list of flashcard sets
        try {
            cardSetArrayAdapter = new ArrayAdapter<FlashCardSet>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, flashCardSets) {
                @NonNull
                @Override
                public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    //fc = flashcard
                    TextView fcSetName = view.findViewById(android.R.id.text1);
                    fcSetName.setText(flashCardSets.get(position).getDeckName());
                    return view;
                }
            };
            final ListView listView = findViewById(R.id.listflashcardsetsforTest);
            listView.setAdapter(cardSetArrayAdapter);
            listView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

            AtomicReference<FlashCardSet> cardSet = new AtomicReference<>();
            //User chooses a flashcard set they want to either turn to a test to or choose its individual contents to ass to a test
            listView.setOnItemClickListener((parent, view, position, id) -> {

                cardSet.set(flashCardSets.get(position));
                Toast.makeText(this, "Selected: " + cardSet.get().getDeckName(), Toast.LENGTH_SHORT).show();
            });

            btnTestfromSet.setOnClickListener(view -> turnSetToTest(cardSet.get()));
            btnOpenFlashcardSet.setOnClickListener(v -> openCardSet(cardSet.get()));
            btnDone.setOnClickListener(v -> doneCreatingTest());

        } catch (final Exception e) {
            Toast.makeText(this, "Error regarding 'Flashcard' sets", Toast.LENGTH_SHORT).show();
        }
    }

    public void doneCreatingTest() {

        //have at least 5 questions minimum in test
        if (mocktest.getMocktestQuestions().size() >= 5) {
            mocktestsStub.insertMockTest(mocktest);
            onBackPressed();
        } else {
            AlertDialog.Builder builder2 = new AlertDialog.Builder(this);
            builder2.setTitle("Test questions minimum")
                    .setMessage("Please have a minimum of 5 flashcards added to your mock test.")
                    .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                    .setCancelable(true)
                    .show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        flashCardSets = flashcards.getFlashCardSets();
        cardSetArrayAdapter.notifyDataSetChanged();
    }

    public void turnSetToTest(FlashCardSet cardSet) {

        if (cardSet != null) {
            List<FlashCard> cardList = cardSet.getFlashCardsSets();

            for (int i = 0; i < cardList.size(); i++)
                mocktest.addFlashcardtoTest(cardList.get(i));

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Added the flashcards to current mock test")
                    .setMessage("You have added all the flash cards in the " + cardSet.getDeckName() + " set to your mock test.")
                    .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                    .setCancelable(true)
                    .show();
        } else {
            AlertDialog.Builder builder2 = new AlertDialog.Builder(this);
            builder2.setTitle("No card set selected!")
                    .setMessage("Select a flash card set to add its flashcards to the mock test.")
                    .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                    .setCancelable(true)
                    .show();

        }
    }

    public void openCardSet(FlashCardSet cardSet) {

        viewSetsLayout.setVisibility(View.GONE);
        viewCardsLayout.setVisibility(View.VISIBLE);
        //add selected flashcards to a mocktest
        Button btnaddCardtoTest = findViewById(R.id.addCardsToMocktest);

        if (cardSet != null) {

            Toast.makeText(this, "Card set name is:" + cardSet.getDeckName(), Toast.LENGTH_SHORT).show();

            ArrayAdapter<FlashCard> cardSetAdapter;
            List<FlashCard> listOfCards = cardSet.getFlashCardsSets();

            //displays the name of the cardSet
            TextView deckName = findViewById(R.id.cardSetName);
            deckName.setText(cardSet.getDeckName());

            //displays the cards contents in  cardSet in a list
            cardSetAdapter = new ArrayAdapter<FlashCard>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, listOfCards) {
                @NonNull
                @Override
                public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    TextView cardQuestion = view.findViewById(android.R.id.text1);
                    cardQuestion.setText(listOfCards.get(position).getQuestion());

                    return view;
                }
            };

            ListView flashcards = findViewById(R.id.flashcardsInSet);
            flashcards.setAdapter(cardSetAdapter);
            flashcards.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);

            SparseBooleanArray checkedItems = flashcards.getCheckedItemPositions();
            ArrayList<FlashCard> selectedCards = new ArrayList<>();


            btnaddCardtoTest.setOnClickListener(v -> {

                for (int i = 0; i < listOfCards.size(); i++) {
                    if (checkedItems.get(i)) { // If the item at position i is checked
                        selectedCards.add(listOfCards.get(i));
                    }
                }

                //add all selected flashcards to mock test
                for (int i = 0; i < selectedCards.size(); i++) {
                    mocktest.addFlashcardtoTest(selectedCards.get(i));
                }

                viewSetsLayout.setVisibility(View.VISIBLE);
                viewCardsLayout.setVisibility(View.GONE);
            });


        } else
            Toast.makeText(this, "Select a flash card set to open.", Toast.LENGTH_SHORT).show();

    }


}
