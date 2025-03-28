package comp3350.examit.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.R;
import comp3350.examit.application.Services;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.objects.Tag;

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

            // Create custom adapter
            StudyGuideAdapter adapter = new StudyGuideAdapter(this, studyGuides);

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
    
    // Custom adapter for study guides
    private class StudyGuideAdapter extends ArrayAdapter<StudyGuide> {
        public StudyGuideAdapter(Context context, List<StudyGuide> studyGuides) {
            super(context, 0, studyGuides);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            // Get the study guide item for this position
            StudyGuide studyGuide = getItem(position);
            
            // Check if an existing view is being reused, otherwise inflate the view
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
            }
            
            // Get views
            TextView titleView = convertView.findViewById(android.R.id.text1);
            TextView ownerView = convertView.findViewById(android.R.id.text2);
            
            // Set the title
            titleView.setText(studyGuide.getTitle());
            
            // Set the tags
            StringBuilder tagView = new StringBuilder();

            ArrayList<Tag> tags = studyGuide.getTags();
            if (tags != null && !tags.isEmpty()) {
                tagView.append(" | Tags: ");
                for (int i = 0; i < tags.size(); i++) {
                    if (i > 0) {
                        tagView.append(", ");
                    }
                    tagView.append(tags.get(i).getTag());
                }
            }
            
            ownerView.setText(tagView.toString());

            return convertView;
        }
    }
} 