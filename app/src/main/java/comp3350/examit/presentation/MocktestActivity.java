package comp3350.examit.presentation;

import android.app.Activity;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.business.QuestionAdapter;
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
    private LinearLayout testHomelayout;
    private RelativeLayout takeTestLayout;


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

        //get user mocktests
        mocktestsStub = Services.getMocktestPersistence();
        testQuestionList = mocktestsStub.getMocktestList();

        //load the display for the lists of mocktests
        testArrayAdapter = new ArrayAdapter<Mocktest>(this, android.R.layout.simple_list_item_single_choice, android.R.id.text1, testQuestionList) {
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

        TextView testname = findViewById(R.id.testName);
        TextView testTimer = findViewById(R.id.testTimer);
        //listview?
        EditText userAnswer = findViewById(R.id.writeAnswer);
        Button submit = findViewById(R.id.btnSubmitAnswer);
        Button closeTest = findViewById(R.id.btnCloseTest);


        if (test != null) {
            testHomelayout.setVisibility(View.GONE);
            takeTestLayout.setVisibility(View.VISIBLE);

            for (int i = 0; i < test.getMocktests().size(); i++) {
                System.out.println(test.getMocktests().get(i).getQuestion());
            }


            testname.setText(test.getTestName());

            //display the questions and traverse though them
            //Setting up the RecyclerView
            RecyclerView recyclerView = findViewById(R.id.mockTestRecyclerView);
//            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));


            List<TestQuestion> questions = test.getMocktests();
            System.out.println("error?");
            QuestionAdapter adapter = new QuestionAdapter(questions);
            System.out.println(" or here error?");
            recyclerView.setAdapter(adapter);
            System.out.println("error? or here");

        } else {
            Toast.makeText(this, "Choose the test you want to take.", Toast.LENGTH_SHORT).show();
        }


        //when buttons get clicked
//        submit.setOnClickListener(view -> );
//        closeTest.setOnClickListener(view -> );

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
