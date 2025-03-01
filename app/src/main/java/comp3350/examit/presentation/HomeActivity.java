package comp3350.examit.presentation;

import comp3350.examit.R;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class HomeActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    public void buttonFlashCardsOnClick(View v) {
        Intent studentsIntent = new Intent(HomeActivity.this, FlashCardActivity.class);
        HomeActivity.this.startActivity(studentsIntent);
    }

    public void buttonStudyGuidesOnClick(View v) {
        Intent studyGuidesIntent = new Intent(HomeActivity.this, CreateStudyGuideActivity.class);
        HomeActivity.this.startActivity(studyGuidesIntent);
    }


}
