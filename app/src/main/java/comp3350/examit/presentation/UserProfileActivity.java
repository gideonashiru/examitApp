package comp3350.examit.presentation;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.objects.User;

public class UserProfileActivity extends AppCompatActivity {
    
    private static final String TAG = "UserProfileActivity";
    private User currentUser;
    private TextView usernameText, emailText;
    private TextView levelText, xpText;
    private TextView ratingText;
    private ProgressBar xpProgressBar;
    private Button btnSignOut;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Toast.makeText(this, "Loading profile...", Toast.LENGTH_SHORT).show();
        
        setContentView(R.layout.activity_user_profile);
        
        // Get current user from session
        try {
            currentUser = Services.getCurrentUser();
            
            if (currentUser == null) {
                // Redirect to login if no user is logged in
                Toast.makeText(this, "No user logged in", Toast.LENGTH_LONG).show();
                finish();
                return;
            }
            
            // Initialize views
            initializeViews();
            
            // Populate user data
            updateUserInterface();
        } catch (Exception e) {
            Log.e(TAG, "Error in onCreate: " + e.getMessage(), e);
            Toast.makeText(this, "Error loading profile: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }
    }
    
    private void initializeViews() {
        try {
            usernameText = findViewById(R.id.textViewUsername);
            emailText = findViewById(R.id.textViewEmail);
            
            levelText = findViewById(R.id.textViewLevel);
            xpText = findViewById(R.id.textViewXP);
            xpProgressBar = findViewById(R.id.progressBarXP);
            
            ratingText = findViewById(R.id.textViewRating);
            
            btnSignOut = findViewById(R.id.btnSignOut);
            
            // Set up logout button click listener
            btnSignOut.setOnClickListener(view -> signOut());
        } catch (Exception e) {
            Log.e(TAG, "Error in initializeViews: " + e.getMessage(), e);
            Toast.makeText(this, "Error initializing views", Toast.LENGTH_LONG).show();
        }
    }
    
    private void updateUserInterface() {
        try {
            // Update basic profile info
            usernameText.setText(currentUser.getUsername());
            emailText.setText(currentUser.getEmail());
            
            // Update XP and level
            levelText.setText(String.valueOf(currentUser.getLevel()));
            String xpInfo = currentUser.getExperiencePoints() + "/" + currentUser.getXpForNextLevel();
            xpText.setText(xpInfo);
            xpProgressBar.setProgress(currentUser.getXpProgressPercent());
            
            // Update rating
            String ratingInfo = String.format("%.1f/5.0", currentUser.getRating());
            ratingText.setText(ratingInfo);
        } catch (Exception e) {
            Log.e(TAG, "Error in updateUserInterface: " + e.getMessage(), e);
            Toast.makeText(this, "Error updating profile", Toast.LENGTH_LONG).show();
        }
    }

    private void signOut() {
        try {
            // 1. Clear session data from SharedPreferences (if you're storing user info there)
            SharedPreferences prefs = getSharedPreferences("ExamItPrefs", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();

            // 2. Clear current user in both Services and UserSession
            Services.setCurrentUser(null);

            // 3. Navigate to HomePageActivity (or your login activity)
            Intent intent = new Intent(UserProfileActivity.this, HomePageActivity.class);
            startActivity(intent);
            finish(); // Prevent returning to HomeActivity
        } catch (Exception e) {
            Log.e(TAG, "Error in signOut: " + e.getMessage(), e);
            Toast.makeText(this, "Error signing out", Toast.LENGTH_LONG).show();
        }
    }
} 