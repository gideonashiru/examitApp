package comp3350.examit.presentation;

import android.app.Activity;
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
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewFlipper;

import androidx.annotation.NonNull;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.TestQuestion;
import comp3350.examit.persistence.MocktestPersistence;

public class MocktestActivity extends Activity {

    private ListView testsList;
    private Button btnCreatetest, btnTaketest;
    private MocktestPersistence mocktestsStub;
    private List<Mocktest> testQuestionList;
    private ArrayAdapter<Mocktest> testArrayAdapter;
    private ViewFlipper flipview;
    private LinearLayout testHomelayout,takeTestLayout;



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mocktest_layout);

        //initialize variables
        btnTaketest = findViewById(R.id.btnTakeMocktest);
        btnCreatetest = findViewById(R.id.btnCreateMocktest);
        testsList = findViewById(R.id.mocktests);

        flipview = findViewById(R.id.viewFlipper);
        testHomelayout = findViewById(R.id.seeAlltests);
        takeTestLayout = findViewById(R.id.takeAtest);

        //set layout
        testHomelayout.setVisibility(View.VISIBLE);
        takeTestLayout.setVisibility(View.GONE);

        //get user mock tests
        mocktestsStub = Services.getMocktestPersistence();
        testQuestionList = mocktestsStub.getMocktestList();

        //load the display for the lists of mock tests
        testArrayAdapter = new ArrayAdapter<Mocktest>(this, android.R.layout.simple_list_item_single_choice, android.R.id.text1, testQuestionList) {
            @NonNull
            @Override
            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                View view = super.getView(position, convertView, parent);

                TextView text1 = view.findViewById(android.R.id.text1);
                text1.setText(testQuestionList.get(position).getTestName());

                return view;
            }
        };
        //display here
        testsList.setAdapter(testArrayAdapter);
        testsList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        AtomicReference<Mocktest> test = new AtomicReference<>();

        //User chooses a flashcard set they want to either add to or look at it's contents
        testsList.setOnItemClickListener((parent, view, position, id) -> {

            test.set(testQuestionList.get(position));
            Toast.makeText(this, "Selected: " + test.get().getTestName(), Toast.LENGTH_SHORT).show();

        });


        btnTaketest.setOnClickListener(v -> takeTest(test.get()));
        btnCreatetest.setOnClickListener(v -> createTest());
    }

    private void takeTest(Mocktest test) {

        TextView testName = findViewById(R.id.testName);
        Button submit = findViewById(R.id.btnSubmitTest);



        if (test != null) {

            testHomelayout.setVisibility(View.GONE);
            takeTestLayout.setVisibility(View.VISIBLE);

            for (int i = 0; i < test.getMocktests().size(); i++) {
                System.out.println(test.getMocktests().get(i).getQuestion());
            }

            testName.setText(test.getTestName());
            List<TestQuestion> questions = test.getMocktests();


            //display the questions and traverse though them
            ArrayAdapter<TestQuestion>  testQuestionArrayAdapter = new ArrayAdapter<TestQuestion>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, questions) {
                @NonNull
                @Override
                public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    TextView cardQuestion = view.findViewById(android.R.id.text1);
//                  cardQuestion.setBackgroundResource(R.drawable.listitem);
                    cardQuestion.setText(questions.get(position).getQuestion());
                    return view;
                }
            };

            ListView testListview = findViewById(R.id.tests);
            testListview.setAdapter(testQuestionArrayAdapter);
            testListview.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

            //ANSWERING EACH QUESTION WHEN CLICKED
            testListview.setOnItemClickListener((parent, view, position, id) ->  {

                //show question bold and ask for answer
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle( questions.get(position).getQuestion() +" ?");

                final EditText inputAnswer  = new EditText(this);
                inputAnswer.setHint("Write your answer here");

                builder.setView(inputAnswer);
                builder.setPositiveButton("Submit Answer", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        if(!inputAnswer.getText().toString().isEmpty()) {
                            questions.get(position).setUserAnswer(inputAnswer.getText().toString());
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

            });

            //WHEN SUBMIT IS CLICKED
            submit.setOnClickListener(v -> {

               int grade =  test.gradeQuestions(questions);

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle("Test result")
                        .setMessage("Your got "+grade+" out of "+questions.size() +" correct.")
                        .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                        .setCancelable(false)
                        .show();

                testHomelayout.setVisibility(View.VISIBLE);
                takeTestLayout.setVisibility(View.GONE);

            });
        }



    }

    private void createTest() {
        Intent intent = new Intent(this, CreateMocktestActivity.class);
        startActivity(intent);
    }

    @Override
    public void onBackPressed() {

        if (takeTestLayout.getVisibility() == View.VISIBLE) {
            testHomelayout.setVisibility(View.VISIBLE);
            takeTestLayout.setVisibility(View.GONE);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        testQuestionList = mocktestsStub.getMocktestList();
        testArrayAdapter.notifyDataSetChanged();
    }
}
