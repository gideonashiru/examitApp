package comp3350.examit.presentation;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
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

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.math.BigDecimal;
import java.util.List;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.business.MockTestManager;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.MockQuestion;

public class MocktestActivity extends AppCompatActivity {

    private ListView testsList, testQuestionsListview;
    private List<Mocktest> mocktestList;
    private ArrayAdapter<Mocktest> testArrayAdapter;
    private LinearLayout testHomelayout, takeTestLayout;
    private MockTestManager mocktestManager;
    private Mocktest selectedTest = null;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mocktest_layout);

        mocktestManager = new MockTestManager(this, Services.getMocktestDBPersistence());
        mocktestList = mocktestManager.getCurrentUserMocktests(Services.getCurrentUser().getUserId());

        Button btnTaketest = findViewById(R.id.btnTakeMocktest);
        Button btnCreatetest = findViewById(R.id.btnCreateMocktest);
        Button btnDeletetest = findViewById(R.id.btnDeleteMocktest);

        testsList = findViewById(R.id.mocktests);
        testHomelayout = findViewById(R.id.seeAlltests);
        takeTestLayout = findViewById(R.id.takeAtest);

        testHomelayout.setVisibility(View.VISIBLE);
        takeTestLayout.setVisibility(View.GONE);

        setupTestListView();

        btnTaketest.setOnClickListener(v -> takeTest(selectedTest));
        btnCreatetest.setOnClickListener(v -> createTest());
        btnDeletetest.setOnClickListener(v -> deleteTest(selectedTest));
    }

    private void deleteTest(Mocktest selectedTest) {
        mocktestManager.deleteMockTest(selectedTest, mocktestList);
        testArrayAdapter.notifyDataSetChanged();
    }

    private void setupTestListView() {

        testArrayAdapter = new ArrayAdapter<Mocktest>(this, android.R.layout.simple_list_item_activated_2, android.R.id.text1, mocktestList) {
            @SuppressLint("SetTextI18n")
            @NonNull
            @Override
            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView text1 = view.findViewById(android.R.id.text1);
                TextView text2 = view.findViewById(android.R.id.text2);

                Mocktest test = mocktestList.get(position);
                text1.setText(test.getTestName());
                text2.setText("Latest test result: " +
                        (test.getTestResult().compareTo(new BigDecimal("-1.00")) == 0 ?
                                "Not taken yet" : test.getTestResult().toPlainString() + "%"));

                return view;
            }
        };
        testsList.setAdapter(testArrayAdapter);
        testsList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        testsList.setOnItemClickListener((parent, view, position, id) -> {
            selectedTest = mocktestList.get(position);
            Toast.makeText(this, "Selected: " + selectedTest.getTestName(), Toast.LENGTH_SHORT).show();
        });
    }

    private void takeTest(Mocktest test) {
        if (test == null) {
            Toast.makeText(this, "Please select a test first", Toast.LENGTH_SHORT).show();
            return;
        }

        testHomelayout.setVisibility(View.GONE);
        takeTestLayout.setVisibility(View.VISIBLE);

        TextView testNameView = findViewById(R.id.testName);
        testQuestionsListview = findViewById(R.id.tests);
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
        testQuestionsListview.setOnItemClickListener((parent, view, position, id) -> askQuestion(questions.get(position), test, position));

        submit.setOnClickListener(v -> submitTest(test, questions));
    }

    private void askQuestion(MockQuestion question, Mocktest test, int position) {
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

    private void submitTest(Mocktest test, List<MockQuestion> questions) {
        testHomelayout.setVisibility(View.VISIBLE);
        takeTestLayout.setVisibility(View.GONE);

        int grade = mocktestManager.gradeQuestions(questions);
        mocktestManager.calculateTestResult(test, grade, questions.size());
        testArrayAdapter.notifyDataSetChanged();

        new AlertDialog.Builder(this)
                .setTitle("Test result")
                .setMessage("You got " + grade + " out of " + questions.size() + " correct.")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .setCancelable(false)
                .show();
    }

    private void createTest() {
        startActivity(new Intent(this, CreateMocktestActivity.class));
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

        if (testsList != null) {
            testsList.clearChoices();
            testsList.requestLayout();
        }

        mocktestList.clear();
        mocktestList.addAll(mocktestManager.getCurrentUserMocktests(Services.getCurrentUser().getUserId()));

        testArrayAdapter.notifyDataSetChanged();
        super.onResume();

    }
}
