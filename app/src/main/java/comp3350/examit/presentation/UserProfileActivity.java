package comp3350.examit.presentation;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import comp3350.examit.R;
import comp3350.examit.application.UserSession;
import comp3350.examit.objects.User;

public class UserProfileActivity extends AppCompatActivity {
    
    private User currentUser;
    private TextView usernameText, userTypeText, emailText;
    private TextView levelText, xpText;
    private ProgressBar xpProgressBar;
    private TextView flashcardCountText, testsCompletedText, studyGuidesCountText;
    private Button logoutButton;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);
        
        // Get current user from session
        currentUser = UserSession.getInstance().getCurrentUser();
        
        if (currentUser == null) {
            // Redirect to login if no user is logged in
            finish();
            return;
        }
        
        // Initialize views
        initializeViews();
        
        // Populate user data
        updateUserInterface();
        
        // Set up logout button
        signOut();
    }
    
    private void initializeViews() {
        usernameText = findViewById(R.id.textViewUsername);
        userTypeText = findViewById(R.id.textViewUserType);
        emailText = findViewById(R.id.textViewEmail);
        
        levelText = findViewById(R.id.textViewLevel);
        xpText = findViewById(R.id.textViewXP);
        xpProgressBar = findViewById(R.id.progressBarXP);
        
        flashcardCountText = findViewById(R.id.textViewFlashcardCount);
        testsCompletedText = findViewById(R.id.textViewTestsCompleted);
        studyGuidesCountText = findViewById(R.id.textViewStudyGuidesCount);
        
        logoutButton = findViewById(R.id.btnSignOut);
    }
    
    private void updateUserInterface() {
        // Update basic profile info
        usernameText.setText(currentUser.getUsername());
        userTypeText.setText(currentUser.getUserType());
        emailText.setText(currentUser.getEmail());
        
        // Update XP and level
        levelText.setText(String.valueOf(currentUser.getLevel()));
        String xpInfo = currentUser.getExperiencePoints() + "/" + currentUser.getXpForNextLevel();
        xpText.setText(xpInfo);
        xpProgressBar.setProgress(currentUser.getXpProgressPercent());
        
        // Update statistics
        flashcardCountText.setText(String.valueOf(currentUser.getFlashcardsCreated()));
        testsCompletedText.setText(String.valueOf(currentUser.getTestsCompleted()));
        studyGuidesCountText.setText(String.valueOf(currentUser.getStudyGuidesCreated()));
    }

    private void signOut() {
        // 1. Clear session data from SharedPreferences (if you're storing user info there)
        SharedPreferences prefs = getSharedPreferences("ExamItPrefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.apply();

        // 2. (Optional) Clear any current user in your global session manager or Services class
        // Services.setCurrentUser(null);

        // 3. Navigate to SignInActivity (or your login activity)
        Intent intent = new Intent(UserProfileActivity.this, HomePageActivity.class);
        startActivity(intent);
        finish(); // Prevent returning to HomeActivity
    }
} 