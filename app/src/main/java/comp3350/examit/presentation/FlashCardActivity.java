package comp3350.examit.presentation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

import comp3350.examit.R;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.stubs.FlashCardPersistenceStub;

public class FlashCardActivity extends Activity {

    private List<FlashCardSet> listCardSets;
    private FlashCardPersistence flashcards;
    private ArrayAdapter<FlashCardSet> flashCardSetArrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcards);

        flashcards = new FlashCardPersistenceStub();

        try {
            listCardSets = flashcards.getFlashCardsSets();
            flashCardSetArrayAdapter = new ArrayAdapter<FlashCardSet>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, listCardSets) {
                @Override
                public View getView(int position, View convertView, ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    TextView text1 = (TextView) view.findViewById(android.R.id.text1);
                    text1.setText(listCardSets.get(position).getDeckName());

                    return view;
                }

            };

            final ListView listView = (ListView) findViewById(R.id.listflashcardsets);
            listView.setAdapter(flashCardSetArrayAdapter);
            listView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);


            listView.setOnItemClickListener((parent, view, position, id) -> {
                FlashCardSet selectedSet = listCardSets.get(position);
                Toast.makeText(this, "Selected: " + selectedSet.getDeckName(), Toast.LENGTH_SHORT).show();
            });


        } catch (final Exception e) {
            Toast.makeText(this, "Error regarding 'Flashcard' sets" , Toast.LENGTH_SHORT).show();
        }
    }



    public void buttonCreateFlashCard(View view){
        // FlashCard flashCard
        Intent intent = new Intent(this, CreateFlashCardActivity.class);
        startActivity(intent);


    }

}
