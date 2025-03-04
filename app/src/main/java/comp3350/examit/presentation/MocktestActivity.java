package comp3350.examit.presentation;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.persistence.MocktestPersistence;

public class MocktestActivity extends Activity {

    private ListView testsList;
    private Button btnCreatetest, btnTaketest;
    private MocktestPersistence mocktestsStub;
    private List<Mocktest> testQuestionList;
    private ArrayAdapter<Mocktest> testArrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mocktest_layout);

        //initialize variables
        btnTaketest = findViewById(R.id.btnTakeMocktest);
        btnCreatetest = findViewById(R.id.btnCreateMocktest);
        testsList = findViewById(R.id.mocktests);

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

    btnTaketest.setOnClickListener(v -> takeTest());
    btnCreatetest.setOnClickListener(v -> createTest());



    }

    private void takeTest(){

    }
    private void createTest(){

    }
}
