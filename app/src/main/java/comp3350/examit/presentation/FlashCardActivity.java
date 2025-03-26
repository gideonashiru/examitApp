package comp3350.examit.presentation;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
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
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.business.FlashCardManager;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.objects.FlashCard;


public class FlashCardActivity extends AppCompatActivity {

    private List<FlashCardSet> listOfCardSets;
    private ArrayAdapter<FlashCardSet> flashCardSetArrayAdapter;
    private Button btndeleteFlashcard, btnEditFlashcard, btndeckName;
    private LinearLayout homeLayout, viewCardLayout;
    private ArrayAdapter<FlashCard> cardSetAdapter;
    private FlashCardManager flashCardManager;
    private ListView flashcardsListview, cardSetsListView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcard_home);

        //gets user flashcards
        flashCardManager = new FlashCardManager(this, Services.getFlashCardDBPersistence());
        listOfCardSets = flashCardManager.getCurrentUserFlashCardSets(Services.getCurrentUser().getUserId() );

        homeLayout = findViewById(R.id.homeLayout);
        viewCardLayout = findViewById(R.id.viewCardLayout);

        //flip layouts
        homeLayout.setVisibility(View.VISIBLE);
        viewCardLayout.setVisibility(View.GONE);

        //Initialize elements
        Button createFlashcard = findViewById(R.id.btnCreateFlashcard);
        Button viewCardSet = findViewById(R.id.btnViewFlashcard);
        Button deleteCardSet = findViewById(R.id.deleteSet);
        btndeleteFlashcard = findViewById(R.id.deleteCard);
        btnEditFlashcard = findViewById(R.id.editCard);

        try {

            flashCardSetArrayAdapter = new ArrayAdapter<FlashCardSet>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, listOfCardSets) {
                @NonNull
                @Override
                public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    TextView fcSetName = (TextView) view.findViewById(android.R.id.text1);
                    fcSetName.setText(listOfCardSets.get(position).getDeckName());

                    return view;
                }

            };

            cardSetsListView = (ListView) findViewById(R.id.listflashcardsets);
            cardSetsListView.setAdapter(flashCardSetArrayAdapter);
            cardSetsListView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

            AtomicReference<FlashCardSet> cardSet = new AtomicReference<>();

            //User chooses a flashcard set they want to either add to or look at it's contents
            cardSetsListView.setOnItemClickListener((parent, view, position, id) -> {

                cardSet.set(listOfCardSets.get(position));
                Toast.makeText(this, "Selected: " + cardSet.get().getDeckName(), Toast.LENGTH_SHORT).show();

            });

            //buttons click
            createFlashcard.setOnClickListener(v -> createFlashCard());
            viewCardSet.setOnClickListener(view -> viewFlashcards(cardSet.get()));
            deleteCardSet.setOnClickListener(v -> deleteCardSet(cardSet.get()));


        } catch (final Exception e) {
            Toast.makeText(this, "Error regarding 'Flashcard' sets", Toast.LENGTH_SHORT).show();
        }
    }


    public void createFlashCard() {

        Intent intent = new Intent(this, CreateFlashCardActivity.class);
        startActivity(intent);
        //finish();
    }

    public void deleteCardSet(FlashCardSet cardSet) {

        if (cardSet != null) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Are you sure you want to delete '" + cardSet.getDeckName() + "' flashcard set?");
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {

                    flashCardManager.deleteFlashCardSet(listOfCardSets, cardSet);
                    flashCardSetArrayAdapter.notifyDataSetChanged();
                }
            });

            builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            builder.show();
        } else {
            Toast.makeText(this, "Select a flash card set to delete.", Toast.LENGTH_SHORT).show();
        }


    }

    public void viewFlashcards(FlashCardSet cardSet) {

        if (cardSet != null) {
            homeLayout.setVisibility(View.GONE);
            viewCardLayout.setVisibility(View.VISIBLE);

            List<FlashCard> listOfCards = cardSet.getflashCards();

            //displays the name of the cardSet
            btndeckName = findViewById(R.id.cardTitle);
            btndeckName.setText(cardSet.getDeckName());
            btndeckName.setOnClickListener(view -> changeDeckName(cardSet));

            //displays the cards contents in  cardSet in a list
            cardSetAdapter = new ArrayAdapter<FlashCard>(this, android.R.layout.simple_list_item_single_choice, android.R.id.text1, listOfCards) {

                @NonNull
                @Override
                public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    TextView cardQuestion = view.findViewById(android.R.id.text1);
                    cardQuestion.setBackgroundResource(R.drawable.listitem);
                    cardQuestion.setText(listOfCards.get(position).getQuestion());

                    return view;
                }
            };

            flashcardsListview = findViewById(R.id.flashcards);
            flashcardsListview.setAdapter(cardSetAdapter);
            flashcardsListview.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

            AtomicReference<FlashCard> flashCard = new AtomicReference<>();
            //FLIPS THE CARD BETWEEN SHOWING QUESTION AND ANSWERS WHEN THE CARD IS CLICKED
            flashcardsListview.setOnItemClickListener((parent, view, position, id) -> {

                TextView text = view.findViewById(android.R.id.text1);

                if (text.getText().toString().equals(listOfCards.get(position).getAnswer())) {
                    text.setText(listOfCards.get(position).getQuestion());
                } else if (text.getText().toString().equals(listOfCards.get(position).getQuestion())) {
                    text.setText(listOfCards.get(position).getAnswer());
                }

                flashCard.set(listOfCards.get(position));
            });

            //CAN ALSO DELETE CARDS WHILE FLIPPING THEM
            btndeleteFlashcard.setOnClickListener(v -> deleteFlashcard(flashCard.get(), cardSet));
            btnEditFlashcard.setOnClickListener(v -> editFlashcard(flashCard.get(), cardSet));

        } else Toast.makeText(this, "Select a flash card set to open ", Toast.LENGTH_SHORT).show();
    }

    private void changeDeckName(FlashCardSet cardSet) {

        if (cardSet != null) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Are you sure you want to rename this card set?");


            final EditText deckName = new EditText(this);
            deckName.setHint("Write new deck name here");
            builder.setView(deckName);
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {

                    if (!deckName.getText().toString().isEmpty()) {

                        flashCardManager.renameDeck(cardSet, deckName.getText().toString());
                        btndeckName.setText(cardSet.getDeckName());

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
        }

    }

    public void editFlashcard(FlashCard card, FlashCardSet cardSet) {
        if (card != null) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Are you sure you want to edit this card?");

            // Create a LinearLayout to hold both EditTexts
            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);

            // Create EditTexts for question and answer input
            final EditText inputQuestion = new EditText(this);
            final EditText inputAnswer = new EditText(this);

            // Set hints for the EditTexts
            inputQuestion.setHint("Write question here");
            inputAnswer.setHint("Write answer here");

            // Add both EditTexts to the layout
            layout.addView(inputQuestion);
            layout.addView(inputAnswer);

            // Set the layout as the dialog view
            builder.setView(layout);

            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {

                    // Check if both inputs are not empty
                    if (!inputAnswer.getText().toString().isEmpty() && !inputQuestion.getText().toString().isEmpty()) {

                        // Edit the card with new inputs
                        flashCardManager.editFlashCard(cardSet, card, inputQuestion.getText().toString(), inputAnswer.getText().toString());

                        // Notify the adapter of data change
                        cardSetAdapter.notifyDataSetChanged();
                    } else {
                        // Show a toast if inputs are empty
                        Toast.makeText(FlashCardActivity.this, "Please enter both question and answer", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();  // Dismiss the dialog
                }
            });

            builder.show();  // Show the dialog

        } else {
            // Show a toast if no card is selected
            Toast.makeText(this, "Select a flash card to Edit.", Toast.LENGTH_SHORT).show();
        }
    }


    public void deleteFlashcard(FlashCard card, FlashCardSet cardSet) {

        if (cardSet != null && card != null) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Are you sure you want to delete this card?");

            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {

                    flashCardManager.deleteFlashCard(cardSet, card);
                    cardSetAdapter.notifyDataSetChanged();
                }
            });

            builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            builder.show();
        } else {
            Toast.makeText(this, "Select a flash card to delete.", Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    public void onBackPressed() {

        if (viewCardLayout.getVisibility() == View.VISIBLE) {
            flashCardSetArrayAdapter.notifyDataSetChanged();
            homeLayout.setVisibility(View.VISIBLE);
            viewCardLayout.setVisibility(View.GONE);

        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onResume() {

        if (flashcardsListview != null) {
            flashcardsListview.clearChoices();
            flashcardsListview.requestLayout();
        }

        if(cardSetsListView != null) {
            cardSetsListView.clearChoices();
            cardSetsListView.requestLayout();
        }

        listOfCardSets.clear();
        listOfCardSets.addAll(flashCardManager.getCurrentUserFlashCardSets( Services.getCurrentUser().getUserId() ));
        flashCardSetArrayAdapter.notifyDataSetChanged();
        super.onResume();


    }


}
