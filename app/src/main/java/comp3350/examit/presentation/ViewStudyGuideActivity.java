package comp3350.examit.presentation;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.Tag;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.TagPersistence;
import comp3350.examit.utilities.SMAccess;
import io.noties.markwon.Markwon;

import java.util.List;

public class ViewStudyGuideActivity extends AppCompatActivity {

    private TextView titleView;
    private TextView contentView;
    private TextView tagsView;
    private Button editButton;
    private Button deleteButton;
    private StudyGuidePersistence studyGuidePersistence;
    private StudyGuide currentGuide;
    private Markwon markwon;
    private User currentUser;

    private boolean isEditMode = false;
    private EditText titleEdit;
    private EditText contentEdit;
    private EditText tagsEdit;
    private CheckBox previewCheck;
    private TextView previewText;
    private Button saveButton;
    private Button cancelButton;
    private View viewLayout;
    private View editLayout;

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
        editLayout = findViewById(R.id.editLayout);
        titleView = findViewById(R.id.textTitle);
        contentView = findViewById(R.id.textContent);
        tagsView = findViewById(R.id.textTags);
        editButton = findViewById(R.id.buttonEdit);
        deleteButton = findViewById(R.id.buttonDelete);
        
        // Edit mode views
        titleEdit = findViewById(R.id.editTitle);
        contentEdit = findViewById(R.id.editContent);
        tagsEdit = findViewById(R.id.editTags);
        previewCheck = findViewById(R.id.checkPreview);
        previewText = findViewById(R.id.textPreview);
        saveButton = findViewById(R.id.buttonSave);
        cancelButton = findViewById(R.id.buttonCancel);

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
                    switchToEditMode();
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

        // Set up edit mode listeners
        contentEdit.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (previewCheck.isChecked()) {
                    updatePreview();
                }
            }
        });

        previewCheck.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // Show preview
                findViewById(R.id.contentInputLayout).setVisibility(View.INVISIBLE);
                findViewById(R.id.textPreview).setVisibility(View.VISIBLE);
                updatePreview();
            } else {
                // Show editor
                findViewById(R.id.contentInputLayout).setVisibility(View.VISIBLE);
                findViewById(R.id.textPreview).setVisibility(View.GONE);
            }
        });

        saveButton.setOnClickListener(v -> saveChanges());
        cancelButton.setOnClickListener(v -> cancelEdit());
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
        
        // Add tags display
        List<Tag> tags = currentGuide.getTags();
        if (tags != null && !tags.isEmpty()) {
            StringBuilder tagsText = new StringBuilder();
            for (Tag tag : tags) {
                if (tagsText.length() > 0) {
                    tagsText.append(", ");
                }
                tagsText.append(tag.getTag());
            }
            tagsView.setText(tagsText.toString());
            tagsView.setVisibility(View.VISIBLE);
        } else {
            tagsView.setVisibility(View.GONE);
        }
    }

    private void switchToEditMode() {
        isEditMode = true;
        viewLayout.setVisibility(View.GONE);
        editLayout.setVisibility(View.VISIBLE);
        
        // Pre-fill the edit fields
        titleEdit.setText(currentGuide.getTitle());
        contentEdit.setText(currentGuide.getContent());
        
        // Pre-fill the tags field
        tagsEdit.setText(SMAccess.tagInOne(currentGuide));
        
        // Default to edit mode (not preview)
        previewCheck.setChecked(false);
        findViewById(R.id.contentInputLayout).setVisibility(View.VISIBLE);
        findViewById(R.id.textPreview).setVisibility(View.GONE);
    }

    private void updatePreview() {
        String markdownContent = contentEdit.getText().toString();
        markwon.setMarkdown(previewText, markdownContent);
    }

    private void saveChanges() {
        String title = titleEdit.getText().toString().trim();
        String content = contentEdit.getText().toString();
        String tags = tagsEdit.getText().toString().trim();
        
        // Validation
        if (title.isEmpty()) {
            Toast.makeText(this, "Please enter a title for your study guide", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (content.isEmpty()) {
            Toast.makeText(this, "Please enter some content for your study guide", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Create updated study guide
        StudyGuide updatedGuide = new StudyGuide(title, currentGuide.getOwner(), content);
        updatedGuide.setID(currentGuide.getID());
        
        // Update tags
        try {
            SMAccess.removeAllTags(currentGuide);
            if(!tags.isEmpty()) {
                SMAccess.addTags(updatedGuide, tags);

                TagPersistence tagDB = Services.getTagPersistence();
                for(Tag tag : updatedGuide.getTags()) {
                    tagDB.insertTag(tag);
                }
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error updating tags: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
        
        try {
            // Update using persistence layer
            StudyGuide savedGuide = studyGuidePersistence.updateStudyGuide(currentGuide, updatedGuide);
            
            if (savedGuide != null) {
                Toast.makeText(this, "Study guide updated successfully!", Toast.LENGTH_SHORT).show();
                currentGuide = savedGuide;
                isEditMode = false;
                viewLayout.setVisibility(View.VISIBLE);
                editLayout.setVisibility(View.GONE);
                displayStudyGuide();
            } else {
                Toast.makeText(this, "Failed to update study guide. Please try again.", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void cancelEdit() {
        isEditMode = false;
        viewLayout.setVisibility(View.VISIBLE);
        editLayout.setVisibility(View.GONE);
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

    @Override
    public void onBackPressed() {
        if (isEditMode) {
            // Ask if user wants to discard changes
            new AlertDialog.Builder(this)
                .setTitle("Discard Changes")
                .setMessage("Are you sure you want to discard your changes?")
                .setPositiveButton("Discard", (dialog, which) -> cancelEdit())
                .setNegativeButton("Continue Editing", null)
                .show();
        } else {
            super.onBackPressed();
        }
    }
} 