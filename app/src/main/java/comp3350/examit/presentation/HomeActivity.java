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
        Intent userIntent = new Intent(HomeActivity.this, FlashCardActivity.class);
        HomeActivity.this.startActivity(userIntent);
    }

    public void buttonMocktestsOnClick(View v){
        Intent userIntent = new Intent(HomeActivity.this, MocktestActivity.class);
        HomeActivity.this.startActivity(userIntent);
    }
    public void buttonFolderOnClick(View v) {
        Intent folderIntent = new Intent(HomeActivity.this, FolderActivity.class);
        startActivity(folderIntent);
    }

    public void buttonStudyGuidesOnClick(View v) {
        Intent studyGuidesIntent = new Intent(HomeActivity.this, CreateStudyGuideActivity.class);
        HomeActivity.this.startActivity(studyGuidesIntent);
    }

    public void buttonStudyGuidesOnClick(View v) {
        Intent studyGuidesIntent = new Intent(HomeActivity.this, CreateStudyGuideActivity.class);
        HomeActivity.this.startActivity(studyGuidesIntent);
    }

    public void buttonStudyGuidesOnClick(View v) {
        Intent studyGuidesIntent = new Intent(HomeActivity.this, CreateStudyGuideActivity.class);
        HomeActivity.this.startActivity(studyGuidesIntent);
    }



}
