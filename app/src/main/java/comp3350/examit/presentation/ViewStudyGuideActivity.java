package comp3350.examit.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.StudyGuidePersistence;
import io.noties.markwon.Markwon;

public class ViewStudyGuideActivity extends AppCompatActivity {

    private TextView titleView;
    private TextView contentView;
    private Button editButton;
    private Button deleteButton;
    private StudyGuidePersistence studyGuidePersistence;
    private StudyGuide currentGuide;
    private Markwon markwon;
    private User currentUser;
    private View viewLayout;
    
    private ActivityResultLauncher<Intent> editStudyGuideLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_study_guide);

        // Initialize persistence
        studyGuidePersistence = Services.getStudyGuidePersistence();
        currentUser = Services.getCurrentUser();
        markwon = Markwon.create(this);

        // Get views
        viewLayout = findViewById(R.id.viewLayout);
        titleView = findViewById(R.id.textTitle);
        contentView = findViewById(R.id.textContent);
        editButton = findViewById(R.id.buttonEdit);
        deleteButton = findViewById(R.id.buttonDelete);
        
        // Register for activity result when editing study guide
        editStudyGuideLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    // Reload the study guide after edit
                    String studyGuideId = result.getData().getStringExtra("STUDY_GUIDE_ID");
                    if (studyGuideId != null) {
                        loadStudyGuide(studyGuideId);
                    }
                }
            }
        );

        // Get study guide ID from intent
        String studyGuideId = getIntent().getStringExtra("STUDY_GUIDE_ID");
        if (studyGuideId == null) {
            Toast.makeText(this, "Error: No study guide specified", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Find the study guide
        loadStudyGuide(studyGuideId);

        // Set up edit button
        editButton.setOnClickListener(v -> {
            if (currentGuide != null) {
                // Only allow editing if the current user is the owner
                if (currentGuide.getOwner().equals(currentUser.getUserId())) {
                    launchEditActivity();
                } else {
                    Toast.makeText(this, "You can only edit your own study guides", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Set up delete button
        deleteButton.setOnClickListener(v -> {
            if (currentGuide != null) {
                if (currentGuide.getOwner().equals(currentUser.getUserId())) {
                    confirmAndDelete();
                } else {
                    Toast.makeText(this, "You can only delete your own study guides", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void loadStudyGuide(String id) {
        // Find the study guide with the given ID
        for (StudyGuide guide : studyGuidePersistence.getAllStudyGuides()) {
            if (guide.getID() != null && guide.getID().equals(id)) {
                currentGuide = guide;
                displayStudyGuide();
                return;
            }
        }
        
        // Study guide not found
        Toast.makeText(this, "Error: Study guide not found", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void displayStudyGuide() {
        // Display the study guide content with markdown formatting
        titleView.setText(currentGuide.getTitle());
        markwon.setMarkdown(contentView, currentGuide.getContent());
    }

    private void launchEditActivity() {
        Intent intent = new Intent(this, CreateStudyGuideActivity.class);
        // Pass the study guide data to edit
        intent.putExtra("EDIT_MODE", true);
        intent.putExtra("STUDY_GUIDE_ID", currentGuide.getID());
        intent.putExtra("STUDY_GUIDE_TITLE", currentGuide.getTitle());
        intent.putExtra("STUDY_GUIDE_CONTENT", currentGuide.getContent());
        
        // Launch the CreateStudyGuideActivity in edit mode
        editStudyGuideLauncher.launch(intent);
    }

    private void confirmAndDelete() {
        new AlertDialog.Builder(this)
            .setTitle("Delete Study Guide")
            .setMessage("Are you sure you want to delete this study guide? This action cannot be undone.")
            .setPositiveButton("Delete", (dialog, which) -> deleteStudyGuide())
            .setNegativeButton("Cancel", null)
            .show();
    }

    private void deleteStudyGuide() {
        try {
            studyGuidePersistence.deleteStudyGuide(currentGuide);
            Toast.makeText(this, "Study guide deleted successfully", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception e) {
            Toast.makeText(this, "Error deleting study guide: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
} 