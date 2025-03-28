package comp3350.examit.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.persistence.StudyGuidePersistence;

public class StudyGuideListActivity extends AppCompatActivity {

    private ListView studyGuideListView;
    private FloatingActionButton fabCreateNew;
    private List<StudyGuide> studyGuides;
    private StudyGuidePersistence studyGuidePersistence;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_study_guide_list);

        // Initialize UI components
        studyGuideListView = findViewById(R.id.listStudyGuides);
        fabCreateNew = findViewById(R.id.fabCreateStudyGuide);

        // Get persistence
        studyGuidePersistence = Services.getStudyGuidePersistence();

        // Set up floating action button to create new study guide
        fabCreateNew.setOnClickListener(v -> {
            Intent intent = new Intent(StudyGuideListActivity.this, CreateStudyGuideActivity.class);
            startActivity(intent);
        });

        // Load study guides
        loadStudyGuides();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh the list when returning to this activity
        loadStudyGuides();
    }

    private void loadStudyGuides() {
        try {
            // Get all study guides
            studyGuides = studyGuidePersistence.getAllStudyGuides();

            // Create adapter for the ListView
            ArrayAdapter<StudyGuide> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    studyGuides
            );

            // Set adapter to ListView
            studyGuideListView.setAdapter(adapter);

            // Handle item clicks
            studyGuideListView.setOnItemClickListener((parent, view, position, id) -> {
                StudyGuide selectedGuide = studyGuides.get(position);
                Intent intent = new Intent(StudyGuideListActivity.this, ViewStudyGuideActivity.class);
                intent.putExtra("STUDY_GUIDE_ID", selectedGuide.getID());
                startActivity(intent);
            });

        } catch (Exception e) {
            Toast.makeText(this, "Error loading study guides: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
} 