package comp3350.examit.presentation;

import static comp3350.examit.R.id.home;
import static comp3350.examit.R.id.viewFlipper;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RatingBar;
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
import comp3350.examit.business.MockTestManager;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.MockQuestion;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.R;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.MocktestPersistence;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.StudyMaterialPersistence;
import comp3350.examit.utilities.SMAccess;
import io.noties.markwon.Markwon;

public class ViewContentActivity extends Activity {
    private StudyMaterial studyMaterial;

    private ViewFlipper flipview;
    private LinearLayout homeLayout, viewCardLayout, viewGuideLayout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_content);
        StudyMaterialPersistence studyMaterialDB = Services.getScPersistence();

        Intent intent = getIntent();
        String studyMaterialID = intent.getStringExtra("studyMaterial");
        System.out.println(studyMaterialID);
        String title = intent.getStringExtra("title");
        int studyMaterialType = intent.getIntExtra("type", 0);
        //Retrieve data from db

        RatingBar ratingBar = findViewById(R.id.ratingBar);
        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {

            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                ratingBar.setIsIndicator(true);
                //float ratingGiven = ratingBar.getRating();
                SMAccess.uploadRating(studyMaterialID, (double)rating);
            }
        });


        flipview = findViewById(viewFlipper);
        homeLayout = findViewById(R.id.homeLayout);
        viewCardLayout = findViewById(R.id.viewCardLayout);
        viewGuideLayout = findViewById(R.id.viewStudyGuideLayout);


        homeLayout.setVisibility(View.VISIBLE);
        viewCardLayout.setVisibility(View.GONE);


        switch (studyMaterialType){
            case 1:

                //Flashcards
                //viewFlashcards((FlashCardSet) studyMaterial);
                FlashCardPersistence flashcardDB = Services.getFlashCardDBPersistence();
                studyMaterial = flashcardDB.getFlashCardFromMatId(studyMaterialID);
                if(studyMaterial != null){
                    viewFlashcards((FlashCardSet) studyMaterial);
                }
                break;
            case 2:
                //Study Guide
                StudyGuidePersistence studyGuideDB = Services.getStudyGuidePersistence();
                studyMaterial = studyGuideDB.getStudyGuideById(studyMaterialID);
                if(studyMaterial != null){
                    viewStudyGuide((StudyGuide) studyMaterial);
                }
                break;
            case 3:
                //Test
                MocktestPersistence mockTestDB = Services.getMocktestDBPersistence();
                studyMaterial = mockTestDB.getMocktestById(studyMaterialID);
                if(studyMaterial != null){
                    takeTest((Mocktest) studyMaterial);
                }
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
            ArrayAdapter<FlashCard> cardSetAdapter = new ArrayAdapter<FlashCard>(this, android.R.layout.simple_list_item_1, android.R.id.text1, listOfCards) {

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

    private void viewStudyGuide(StudyGuide sg){
        homeLayout.setVisibility(View.GONE);
        viewGuideLayout.setVisibility(View.VISIBLE);
        TextView titleView = findViewById(R.id.textTitle);
        TextView contentView = findViewById(R.id.textContent);
        Markwon markwon = Markwon.create(this);
        titleView.setText(sg.getTitle());
        markwon.setMarkdown(contentView, sg.getContent());
    }

    private void takeTest(Mocktest test) {
        if (test == null) {
            Toast.makeText(this, "Please select a test first", Toast.LENGTH_SHORT).show();
            return;
        }
        LinearLayout takeTestLayout = findViewById(R.id.takeAtest);
        MockTestManager mocktestManager = new MockTestManager(this, Services.getMocktestDBPersistence());



        homeLayout.setVisibility(View.GONE);
        takeTestLayout.setVisibility(View.VISIBLE);

        TextView testNameView = findViewById(R.id.testName);
        ListView testQuestionsListview = findViewById(R.id.tests);
        Button submit = findViewById(R.id.btnSubmitTest);

        testNameView.setText(test.getTestName());
        List<MockQuestion> questions = mocktestManager.getMocktestQuestions(test);


        ArrayAdapter<MockQuestion> testQuestionArrayAdapter = new ArrayAdapter<MockQuestion>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, questions) {
            @NonNull
            @Override
            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                ((TextView) view.findViewById(android.R.id.text1)).setText(questions.get(position).getQuestion());
                return view;
            }
        };
        testQuestionsListview.setAdapter(testQuestionArrayAdapter);
        testQuestionsListview.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        testQuestionsListview.setOnItemClickListener((parent, view, position, id) -> askQuestion(questions.get(position), test, position, mocktestManager));

        submit.setOnClickListener(v -> submitTest(test, questions, mocktestManager));
    }

    private void askQuestion(MockQuestion question, Mocktest test, int position, MockTestManager mocktestManager) {
        List<String> choices = mocktestManager.getSubstituteAnswers(test, position);
        final int[] selectedChoice = {-1};

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(question.getQuestion())
                .setSingleChoiceItems(choices.toArray(new String[0]), -1, (dialog, which) -> selectedChoice[0] = which)
                .setPositiveButton("Submit", (dialog, which) -> {
                    if (selectedChoice[0] != -1) {
                        question.setUserAnswer(choices.get(selectedChoice[0]));
                    } else {
                        Toast.makeText(this, "Select a choice to submit!", Toast.LENGTH_SHORT).show();
                    }
                    dialog.dismiss();
                })
                .setNegativeButton("Cancel", (dialog, which) -> dialog.cancel())
                .setCancelable(false)
                .show();
    }

    private void submitTest(Mocktest test, List<MockQuestion> questions, MockTestManager mocktestManager) {

        int grade = mocktestManager.gradeQuestions(questions);
        mocktestManager.calculateTestResult(test, grade, questions.size());

        new AlertDialog.Builder(this)
                .setTitle("Test result")
                .setMessage("You got " + grade + " out of " + questions.size() + " correct.")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .setCancelable(false)
                .show();
    }

    private void uploadRating(RatingBar ratingBar, String smID){
        System.out.println("Setting");
        ratingBar.setIsIndicator(true);
        float ratingGiven = ratingBar.getRating();
        SMAccess.uploadRating(smID, (double)ratingGiven);
    }
}
