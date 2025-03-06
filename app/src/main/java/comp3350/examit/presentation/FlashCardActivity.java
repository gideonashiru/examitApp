package comp3350.examit.presentation;

import static comp3350.examit.R.id.viewFlipper;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewFlipper;

import androidx.annotation.NonNull;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import comp3350.examit.R;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.stubs.FlashCardPersistenceStub;

public class FlashCardActivity extends Activity {

    private List<FlashCardSet> listCardSets;
    private FlashCardPersistence flashcards;
    private ArrayAdapter<FlashCardSet> flashCardSetArrayAdapter;
    private Button createFlashcard, viewCardSet;
    private ViewFlipper flipHomeandViewFc;
    private LinearLayout homeLayout, viewCardLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcard_home);

        //HAVE TO CHANGE THIS
        flashcards = new FlashCardPersistenceStub();

        flipHomeandViewFc = findViewById(viewFlipper);
        homeLayout = findViewById(R.id.homeLayout);
        viewCardLayout = findViewById(R.id.viewCardLayout);

        homeLayout.setVisibility(View.VISIBLE);
        viewCardLayout.setVisibility(View.GONE);

        //Initialize elements
        createFlashcard = findViewById(R.id.btnCreateFlashcard);
        viewCardSet = findViewById(R.id.btnViewFlashcard);

        try {
            listCardSets = flashcards.getFlashCardsSets();
            flashCardSetArrayAdapter = new ArrayAdapter<FlashCardSet>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, listCardSets) {
                @NonNull
                @Override
                public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    //fc = flashcard
                    TextView fcSetName = (TextView) view.findViewById(android.R.id.text1);
                    fcSetName.setText(listCardSets.get(position).getDeckName());

                    return view;
                }

            };

            final ListView listView = (ListView) findViewById(R.id.listflashcardsets);
            listView.setAdapter(flashCardSetArrayAdapter);
            listView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

            AtomicReference<FlashCardSet> cardSet = new AtomicReference<>();

            //User chooses a flashcard set they want to either add to or look at it's contents
            listView.setOnItemClickListener((parent, view, position, id) -> {

                cardSet.set(listCardSets.get(position));
                Toast.makeText(this, "Selected: " + cardSet.get().getDeckName(), Toast.LENGTH_SHORT).show();

            });

            createFlashcard.setOnClickListener(v -> createFlashCard());
            viewCardSet.setOnClickListener(view -> viewFlashcards(cardSet.get()));

        } catch (final Exception e) {
            Toast.makeText(this, "Error regarding 'Flashcard' sets", Toast.LENGTH_SHORT).show();
        }
    }


    public void createFlashCard() {

        Intent intent = new Intent(this, CreateFlashCardActivity.class);
        startActivity(intent);
    }

    public void viewFlashcards(FlashCardSet cardSet) {

        homeLayout.setVisibility(View.GONE);
        viewCardLayout.setVisibility(View.VISIBLE);

        ArrayAdapter<FlashCard> cardSetAdapter;
        List<FlashCard> listOfCards = cardSet.getFlashCardsSets();

        //displays the name of the cardSet
        TextView deckName = findViewById(R.id.cardTitle);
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

        ListView flashcards = findViewById(R.id.flashcards);
        flashcards.setAdapter(cardSetAdapter);

        //FLIPS THE CARD BETWEEN SHOWING QUESTION AND ANSWERS WHEN THE CARD IS CLICKED
        flashcards.setOnItemClickListener((parent, view, position, id) -> {
            TextView text = view.findViewById(android.R.id.text1);

            if (text.getText().toString().equals(listOfCards.get(position).getAnswer())) {
                text.setText(listOfCards.get(position).getQuestion());
            } else if (text.getText().toString().equals(listOfCards.get(position).getQuestion())) {
                text.setText(listOfCards.get(position).getAnswer());
            }
        });
    }

    @Override
    public void onBackPressed() {

        if (viewCardLayout.getVisibility() == View.VISIBLE) {
            homeLayout.setVisibility(View.VISIBLE);
            viewCardLayout.setVisibility(View.GONE);
        } else {
            super.onBackPressed();
        }
    }

}
