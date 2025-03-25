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

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

import comp3350.examit.application.Services;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.R;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.StudyMaterialPersistence;

public class ViewContentActivity extends Activity {
    private StudyMaterial studyMaterial;

    private ViewFlipper flipview;
    private LinearLayout homeLayout, viewCardLayout, viewGuideLayout;

    private StudyMaterialPersistence studyMaterialDB;

    private FlashCardPersistence flashcardDB;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_content);
        studyMaterialDB = Services.getScPersistence();

        Intent intent = getIntent();
        String studyMaterialID = intent.getStringExtra("studyMaterial");
        System.out.println(studyMaterialID);
        String title = intent.getStringExtra("title");
        int studyMaterialType = intent.getIntExtra("type", 0);
        //Retrieve data from db


        flipview = findViewById(viewFlipper);
        homeLayout = findViewById(R.id.homeLayout);
        viewCardLayout = findViewById(R.id.viewCardLayout);
        viewGuideLayout = findViewById(R.id.viewGuideLayout);


        homeLayout.setVisibility(View.VISIBLE);
        viewCardLayout.setVisibility(View.GONE);


        switch (studyMaterialType){
            case 1:
                System.out.println("Running");
                //Flashcards
                //viewFlashcards((FlashCardSet) studyMaterial);
                flashcardDB = Services.getFlashCardPersistence();
                List<FlashCardSet> listOfSets = flashcardDB.getFlashCardSets();
                System.out.println(listOfSets.size());
                FlashCardSet target = null;
                for (FlashCardSet oneSet: listOfSets
                     ) {

                    if(Objects.equals(oneSet.getID(), studyMaterialID)){
                        target = oneSet;
                        System.out.println("Found");
                        break;
                    }
                }

                if(target != null){
                    viewFlashcards(target);
                }
                break;
            case 2:
                //Study Guide
                try {
                    String content = studyMaterialDB.getStudyGuideByID(studyMaterialID);
                    viewStudyGuide(title, content);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                break;
            case 3:
                //Test
                break;
        }


    }

    public void viewFlashcards(FlashCardSet cardSet) {

        if (cardSet != null) {
            homeLayout.setVisibility(View.GONE);
            viewCardLayout.setVisibility(View.VISIBLE);

            List<FlashCard> listOfCards = cardSet.getflashCards();

            //displays the name of the cardSet
            Button btndeckName = findViewById(R.id.cardTitle);
            btndeckName.setText(cardSet.getDeckName());

            //displays the cards contents in  cardSet in a list
//            cardSetAdapter = new ArrayAdapter<FlashCard>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, listOfCards) {
            ArrayAdapter<FlashCard> cardSetAdapter = new ArrayAdapter<FlashCard>(this, android.R.layout.simple_list_item_single_choice, android.R.id.text1, listOfCards) {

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

            ListView flashcardsListview = findViewById(R.id.flashcards);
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


        } else Toast.makeText(this, "Select a flash card set to open ", Toast.LENGTH_SHORT).show();


    }

    private void viewStudyGuide(String title, String content){

        if(title != null && content != null){
            homeLayout.setVisibility(View.GONE);
            viewGuideLayout.setVisibility(View.VISIBLE);

            Button btndeckName = findViewById(R.id.guideTitle);
            btndeckName.setText(title);
            TextView itemContent = findViewById(R.id.guideContent);
            itemContent.setText(content);
        }
        else{
            finish();
        }
    }
}
