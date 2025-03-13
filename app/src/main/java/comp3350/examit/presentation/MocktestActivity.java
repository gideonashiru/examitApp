package comp3350.examit.presentation;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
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
import comp3350.examit.application.Services;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.MockQuestion;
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
        testArrayAdapter = new ArrayAdapter<Mocktest>(this, android.R.layout.simple_list_item_activated_2, android.R.id.text1, testQuestionList) {
            @SuppressLint("SetTextI18n")
            @NonNull
            @Override
            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                // Reuse or create new view
                View view = super.getView(position, convertView, parent);

                // Set the test name (text1)
                TextView text1 = view.findViewById(android.R.id.text1);
                text1.setText(testQuestionList.get(position).getTestName());

                // Get the latest test result
                String testResult = "";
                if (testQuestionList.get(position).getTestResult() == -1)
                    testResult = "Not taken test yet";
                else
                    testResult = Double.toString(testQuestionList.get(position).getTestResult()) + "%";

                // Set the test result (text2)
                TextView text2 = view.findViewById(android.R.id.text2);
                text2.setText("Latest test result: " + testResult);

                // Return the view with both text1 and text2 populated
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

            testName.setText(test.getTestName());
            List<MockQuestion> questions = test.getMocktestQuestions();


            //display the questions and traverse though them
            ArrayAdapter<MockQuestion>  testQuestionArrayAdapter = new ArrayAdapter<MockQuestion>(this, android.R.layout.simple_list_item_activated_1, android.R.id.text1, questions) {
                @NonNull
                @Override
                public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);

                    TextView cardQuestion = view.findViewById(android.R.id.text1);
                    cardQuestion.setText(questions.get(position).getQuestion());
                    return view;
                }
            };

            ListView testListview = findViewById(R.id.tests);
            testListview.setAdapter(testQuestionArrayAdapter);
            testListview.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

            //ANSWERING EACH QUESTION WHEN CLICKED
            testListview.setOnItemClickListener((parent, view, position, id) -> {

                MockQuestion currentQuestion = questions.get(position);
                List<String> choices = test.getSubstituteAnswers(position );

                // Track the selected item
                final int[] selectedChoice = {-1};

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle(currentQuestion.getQuestion());

                builder.setSingleChoiceItems(choices.toArray(new String[0]), -1, (dialog, which) -> {
                    // Track the user's selection
                    selectedChoice[0] = which;
                    System.out.println("- answer | user chose  - " + choices.get(which));
                });

                builder.setPositiveButton("Submit", (dialog, which) -> {
                    if (selectedChoice[0] != -1) {

                        System.out.println("user submitted - " + choices.get(selectedChoice[0]));

                        currentQuestion.setUserAnswer(choices.get(selectedChoice[0]));

                    } else {
                        System.out.println("No answer selected");
                        Toast.makeText(this, "Select a choice to submit!", Toast.LENGTH_SHORT).show();
                    }
                    dialog.dismiss();
                });

                builder.setNegativeButton("Cancel", (dialog, which) -> {
                    dialog.cancel();
                });

                builder.setCancelable(false);
                builder.show();
            });


            //WHEN SUBMIT IS CLICKED
            submit.setOnClickListener(v -> {

                testHomelayout.setVisibility(View.VISIBLE);
                takeTestLayout.setVisibility(View.GONE);

                int grade =  test.gradeQuestions(questions);
                test.calculateTestResult(grade, questions.size());
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle("Test result")
                        .setMessage("Your got "+grade+" out of "+questions.size() +" correct.")
                        .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                        .setCancelable(false)
                        .show();
            });



        }//if statement end

        testArrayAdapter.notifyDataSetChanged();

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
