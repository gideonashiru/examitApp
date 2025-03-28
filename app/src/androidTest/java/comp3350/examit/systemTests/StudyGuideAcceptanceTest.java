package comp3350.examit.systemTests;

import org.junit.runner.RunWith;
import org.junit.Before;

import java.io.File;
import java.io.IOException;
import comp3350.examit.R;

import comp3350.examit.persistence.hsqldb.PersistenceException;
import comp3350.examit.presentation.HomePageActivity;
import comp3350.examit.utils.TestUtils;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.ViewInteraction;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import static androidx.test.espresso.Espresso.closeSoftKeyboard;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;


import org.junit.Rule;
import org.junit.Test;
import org.junit.After;

import androidx.test.ext.junit.rules.ActivityScenarioRule;

@RunWith(AndroidJUnit4.class)
public class StudyGuideAcceptanceTest {

    private File tempDB;

    @Rule
    public ActivityScenarioRule<HomePageActivity> activityRule = new ActivityScenarioRule<>(HomePageActivity.class);

    @Before
    public void setup() throws IOException {
        this.tempDB = TestUtils.copyDB(); // Copy test DB
        try {
            // Create a temporary database for testing
            this.tempDB = TestUtils.copyDB();
        } catch (Exception e) {
            throw new PersistenceException("FlashCardAcceptanceTest Failed to copy database: " + e.getMessage(), null);
        }
    }

    @After
    public void tearDown() {
        // Delete the temporary database only if it exists
        if (tempDB != null && tempDB.exists()) {
            tempDB.delete();
        }
        activityRule.getScenario().close();
    }

    @Test
    public void testStudyGuide() {
        loginToSystem();
        createStudyGuide();
        signOut();
    }

    private void createStudyGuide() {
        onView(withId(R.id.buttonStudyGuides)).perform(click());

        try {
            Thread.sleep(500);
        }catch (InterruptedException e){
            e.printStackTrace(); }


        ViewInteraction inputTitle = Espresso.onView(ViewMatchers.withHint("Study Guide Title"));
        inputTitle.perform(typeText("Sample Mocktest"));

        ViewInteraction input = Espresso.onView(ViewMatchers.withHint("Enter markdown content here"));
        input.perform(typeText("Sample text for study guide."));
        closeSoftKeyboard();

        onView(withId(R.id.buttonInsertFlashcards)).perform(click());
        onView((withText("Flashcards for Test"))).perform(click());

        onView(withId(R.id.checkPreview)).perform(click());
        onView(withId(R.id.buttonSave)).perform(click());
    }

    private void loginToSystem() {
        onView(withId(R.id.buttonLogin)).perform(click());
        onView(withId(R.id.editTextEmail)).perform(typeText("alice@example.com"));
        onView(withId(R.id.editTextPassword)).perform(typeText("hashedPwd1"));
        closeSoftKeyboard();
        onView(withId(R.id.buttonLogin)).perform(click());

        // Add a delay to allow for transition and loading
        try {
            Thread.sleep(2500); // 2.5-second delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        //Leads to HomeActivity
    }

    private void signOut() {
        // Ensure we found the sign-out button
        onView(withId(R.id.btnSignOut)).perform(click());
    }

}
