package comp3350.examit.presentation;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import io.noties.markwon.Markwon;
import comp3350.examit.R;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.stubs.FlashCardPersistenceStub;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.application.Services;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.UserPersistence;

public class CreateStudyGuideActivity extends AppCompatActivity {

    private EditText contentEdit;
    private EditText titleEdit;
    private TextView previewText;
    private CheckBox previewCheck;
    private Button saveButton;
    private Button insertFlashcardsButton;
    private Markwon markwon;
    private FlashCardPersistence flashcardPersistence;
    private StudyGuidePersistence studyGuidePersistence;
    private String currentUser = "user@example.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_study_guide);

        contentEdit = findViewById(R.id.editContent);
        titleEdit = findViewById(R.id.editTitle);
        previewText = findViewById(R.id.textPreview);
        previewCheck = findViewById(R.id.checkPreview);
        saveButton = findViewById(R.id.buttonSave);
        insertFlashcardsButton = findViewById(R.id.buttonInsertFlashcards);
        markwon = Markwon.create(this);

        // Initialize persistence layers
        flashcardPersistence = new FlashCardPersistenceStub();
        studyGuidePersistence = Services.getStudyGuidePersistence();

        getCurrentUser();

        contentEdit.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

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
                contentEdit.setVisibility(View.INVISIBLE);
                findViewById(R.id.textPreview).setVisibility(View.VISIBLE);
                updatePreview();
            } else {
                // Show editor
                contentEdit.setVisibility(View.VISIBLE);
                findViewById(R.id.textPreview).setVisibility(View.GONE);
            }
        });

        saveButton.setOnClickListener(v -> save());

        // Set up the insert flashcards button
        insertFlashcardsButton.setOnClickListener(v -> showFlashcardSetSelection());
    }

    private void updatePreview() {
        String markdownContent = contentEdit.getText().toString();
        markwon.setMarkdown(previewText, markdownContent);
    }

    private void save() {
        String title = titleEdit.getText().toString().trim();
        String content = contentEdit.getText().toString();
        
        // Validation
        if (title.isEmpty()) {
            Toast.makeText(this, "Please enter a title for your study guide", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (content.isEmpty()) {
            Toast.makeText(this, "Please enter some content for your study guide", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Create a new StudyGuide object
        StudyGuide studyGuide = new StudyGuide(title, currentUser, content);
        
        try {
            // Save to database using persistence layer
            StudyGuide savedGuide = studyGuidePersistence.insertStudyGuide(studyGuide);
            
            if (savedGuide != null) {
                Toast.makeText(this, "Study guide saved successfully!", Toast.LENGTH_SHORT).show();
                // Return to previous activity
                finish();
            } else {
                Toast.makeText(this, "Failed to save study guide. Please try again.", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void showFlashcardSetSelection() {
        List<FlashCardSet> flashcardSets = flashcardPersistence.getFlashCardsSets();

        if (flashcardSets.isEmpty()) {
            Toast.makeText(this, "No flashcard sets available", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create array of set names for the dialog
        String[] setNames = new String[flashcardSets.size()];
        for (int i = 0; i < flashcardSets.size(); i++) {
            setNames[i] = flashcardSets.get(i).getDeckName();
        }

        // Show dialog to select flashcard set
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Flashcard Set")
                .setItems(setNames, (dialog, which) -> {
                    FlashCardSet selectedSet = flashcardSets.get(which);
                    insertFlashcardSetAsMarkdown(selectedSet);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void insertFlashcardSetAsMarkdown(FlashCardSet flashCardSet) {
        // Build markdown representation of the flashcard set
        StringBuilder markdown = new StringBuilder();
        markdown.append("\n\n## Flashcard Set: ").append(flashCardSet.getDeckName()).append("\n\n");

        List<FlashCard> cards = flashCardSet.getFlashCardsSets();
        for (int i = 0; i < cards.size(); i++) {
            FlashCard card = cards.get(i);
            markdown.append("### Card ").append(i + 1).append("\n\n");
            markdown.append("**Question**: ").append(card.getQuestion()).append("\n\n");
            markdown.append("**Answer**: ").append(card.getAnswer()).append("\n\n");
            markdown.append("---\n\n");
        }

        // Insert at current cursor position
        int cursorPosition = contentEdit.getSelectionStart();
        Editable editable = contentEdit.getText();
        editable.insert(cursorPosition, markdown.toString());

        // Update preview if active
        if (previewCheck.isChecked()) {
            updatePreview();
        }

        Toast.makeText(this, "Flashcard set inserted", Toast.LENGTH_SHORT).show();
    }

    private void getCurrentUser() {

        
    }
}