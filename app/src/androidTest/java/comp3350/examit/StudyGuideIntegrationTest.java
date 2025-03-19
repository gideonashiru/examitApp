package comp3350.examit;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.contrib.RecyclerViewActions;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

import comp3350.examit.application.Services;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.presentation.CreateStudyGuideActivity;
import comp3350.examit.presentation.StudyGuideListActivity;
import comp3350.examit.presentation.ViewStudyGuideActivity;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class StudyGuideIntegrationTest {
    
    private StudyGuidePersistence studyGuidePersistence;
    private StudyGuide testGuide;
    
    @Before
    public void setUp() {
        // Initialize persistence
        studyGuidePersistence = Services.getStudyGuidePersistence();
        
        // Create a test study guide
        testGuide = new StudyGuide("Test Study Guide", "test_user", "# Test Content\n\nThis is a test.");
        studyGuidePersistence.insertStudyGuide(testGuide);
    }
    
    @After
    public void tearDown() {
        // Clean up after test
        studyGuidePersistence.deleteStudyGuide(testGuide);
    }
    
    @Test
    public void testCreateStudyGuide() {
        // Launch the create activity
        try (ActivityScenario<CreateStudyGuideActivity> scenario = ActivityScenario.launch(CreateStudyGuideActivity.class)) {
            // Enter title and content
            onView(withId(R.id.editTitle)).perform(typeText("Integration Test Guide"), closeSoftKeyboard());
            onView(withId(R.id.editContent)).perform(typeText("# Integration Test\n\nThis is a test."), closeSoftKeyboard());
            
            // Try preview
            onView(withId(R.id.checkPreview)).perform(click());
            onView(withId(R.id.textPreview)).check(matches(isDisplayed()));
            
            // Turn off preview
            onView(withId(R.id.checkPreview)).perform(click());
            
            // Save the study guide
            onView(withId(R.id.buttonSave)).perform(click());
        }
        
        // Verify the study guide was saved
        boolean found = false;
        List<StudyGuide> guides = studyGuidePersistence.getAllStudyGuides();
        for (StudyGuide guide : guides) {
            if ("Integration Test Guide".equals(guide.getTitle())) {
                found = true;
                // Clean up - delete the guide we just created
                studyGuidePersistence.deleteStudyGuide(guide);
                break;
            }
        }
        assert found : "Study guide was not created successfully";
    }
    
    @Test
    public void testViewStudyGuide() {
        // Create intent with study guide ID
        Intent intent = new Intent(ApplicationProvider.getApplicationContext(), ViewStudyGuideActivity.class);
        intent.putExtra("STUDY_GUIDE_ID", testGuide.getID());
        
        // Launch the view activity
        try (ActivityScenario<ViewStudyGuideActivity> scenario = ActivityScenario.launch(intent)) {
            // Check that the title and content are displayed correctly
            onView(withId(R.id.textTitle)).check(matches(withText(testGuide.getTitle())));
            // Can't easily check markdown content, but we can verify the view is displayed
            onView(withId(R.id.textContent)).check(matches(isDisplayed()));
        }
    }
    
    @Test
    public void testEditStudyGuide() {
        // Create intent with study guide ID
        Intent intent = new Intent(ApplicationProvider.getApplicationContext(), ViewStudyGuideActivity.class);
        intent.putExtra("STUDY_GUIDE_ID", testGuide.getID());
        
        // Launch the view activity
        try (ActivityScenario<ViewStudyGuideActivity> scenario = ActivityScenario.launch(intent)) {
            // Click edit button
            onView(withId(R.id.buttonEdit)).perform(click());
            
            // Verify we're in edit mode
            onView(withId(R.id.editTitle)).check(matches(isDisplayed()));
            onView(withId(R.id.editContent)).check(matches(isDisplayed()));
            
            // Edit the title and content
            onView(withId(R.id.editTitle)).perform(replaceText("Updated Test Guide"));
            onView(withId(R.id.editContent)).perform(replaceText("# Updated Content\n\nThis guide has been updated."), closeSoftKeyboard());
            
            // Save changes
            onView(withId(R.id.buttonSave)).perform(click());
            
            // Verify we're back in view mode with updated content
            onView(withId(R.id.textTitle)).check(matches(withText("Updated Test Guide")));
        }
        
        // Verify the changes were saved to the database
        StudyGuide updated = null;
        List<StudyGuide> guides = studyGuidePersistence.getAllStudyGuides();
        for (StudyGuide guide : guides) {
            if (guide.getID() != null && guide.getID().equals(testGuide.getID())) {
                updated = guide;
                break;
            }
        }
        assert updated != null : "Updated study guide not found";
        assert "Updated Test Guide".equals(updated.getTitle()) : "Study guide title was not updated correctly";
    }
} 