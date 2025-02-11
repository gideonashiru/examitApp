package comp3350.srsys.presentation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Collections;
import java.util.List;

import comp3350.srsys.R;
import comp3350.srsys.business.ListOfFlashcardSets;
import comp3350.srsys.objects.FlashCard;
import comp3350.srsys.objects.FlashCardSet;
import comp3350.srsys.objects.Student;
import comp3350.srsys.persistence.FlashCardPersistence;
import comp3350.srsys.persistence.stubs.FlashCardStub;

public class FlashCardActivity extends Activity {

    private List<FlashCardSet> listCardSets;
    private FlashCardPersistence flashcards;
    private ArrayAdapter<FlashCardSet> flashCardSetArrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_open_flashcards);

        flashcards = new FlashCardStub();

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
            Messages.fatalError(this, e.getMessage());
        }

        Button btnCreateFlashCard = findViewById(R.id.btnCreateFlashcard);
        btnCreateFlashCard.setOnClickListener(v ->buttonCreateFlashCard());
    }



    public void buttonCreateFlashCard(){
       // FlashCard flashCard
        Intent intent = new Intent(this, CreateFlashCardActivity.class);
        startActivity(intent);


    }

}



