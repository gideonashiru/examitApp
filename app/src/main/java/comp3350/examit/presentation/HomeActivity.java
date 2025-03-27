package comp3350.examit.presentation;

import comp3350.examit.R;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class HomeActivity extends Activity {

    private Button btnSignOut;
    private Button btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize buttons
        btnSignOut = findViewById(R.id.btnSignOut);
        btnProfile = findViewById(R.id.btnProfile);

        // Set up click listeners
        btnSignOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                signOut();
            }
        });

        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent profileIntent = new Intent(HomeActivity.this, UserProfileActivity.class);
                startActivity(profileIntent);
            }
        });
    }

    // Sign out logic
    private void signOut() {
        // 1. Clear session data from SharedPreferences (if you're storing user info there)
        SharedPreferences prefs = getSharedPreferences("ExamItPrefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.apply();

        // 2. (Optional) Clear any current user in your global session manager or Services class
        // Services.setCurrentUser(null);

        // 3. Navigate to SignInActivity (or your login activity)
        Intent intent = new Intent(HomeActivity.this, HomePageActivity.class);
        startActivity(intent);
        finish(); // Prevent returning to HomeActivity
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    // Existing button click handlers:
    public void buttonFlashCardsOnClick(View v) {
        Intent userIntent = new Intent(HomeActivity.this, FlashCardActivity.class);
        HomeActivity.this.startActivity(userIntent);
    }

    public void buttonStudyGuidesOnClick(View v) {
        Intent userIntent = new Intent(HomeActivity.this, StudyGuideListActivity.class);
        HomeActivity.this.startActivity(userIntent);
    }

    public void buttonMocktestsOnClick(View v) {
        Intent userIntent = new Intent(HomeActivity.this, MocktestActivity.class);
        HomeActivity.this.startActivity(userIntent);
    }

    public void buttonFolderOnClick(View v) {
        Intent folderIntent = new Intent(HomeActivity.this, FolderActivity.class);
        startActivity(folderIntent);
    }

    public void buttonMaterialListOnClick(View v) {
        Intent userIntent = new Intent(HomeActivity.this, MaterialListActivity.class);
        HomeActivity.this.startActivity(userIntent);
    }
}
