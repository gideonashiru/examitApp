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
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;

import org.junit.Rule;
import org.junit.Test;
import org.junit.After;

import androidx.test.ext.junit.rules.ActivityScenarioRule;


@RunWith(AndroidJUnit4.class)
public class FlashCardAcceptanceTest {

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

    // Tests creates a flashcard set and saves a Flashcard into the created set
    // then edits the created card, deletes it and then deletes the card set
    @Test
    public void testFlashcardFeatures() {
        loginToSystem();
        insertFlashcard();
        //go back to confirm its there
        pressBack();
        editFlashcard();
        deleteFlashcard();
        pressBack();
        deleteFlashcardSet();
        pressBack();
        signOut();
    }

    private void deleteFlashcardSet() {
        onView(withId(R.id.deleteSet)).perform(click());
        Espresso.onView(ViewMatchers.withText("OK")).perform(click());

    }

    private void deleteFlashcard() {
        onView(withId(R.id.deleteCard)).perform(click());
        Espresso.onView(ViewMatchers.withText("OK")).perform(click());
    }


    public void editFlashcard() {

        try {
            Thread.sleep(2500);
        }catch (InterruptedException e){
            e.printStackTrace(); }

        onView(withText("Sample Flashcard Set")).perform(click()); //opens the flashcard set
        onView(withId(R.id.btnViewFlashcard)).perform(click());
        // first click back and forth on the card then, edit the flashcard in the set
        onView(withText("q1")).perform(click());
        Espresso.onView(ViewMatchers.withText("a1")).check(matches(ViewMatchers.isDisplayed()));
        onView(withText("a1")).perform(click());

        //edit the card
        onView(withId(R.id.editCard)).perform(click());
        ViewInteraction newQ = Espresso.onView(ViewMatchers.withHint("Write question here"));
        newQ.perform(typeText("new q1"));

        ViewInteraction inputTag = Espresso.onView(ViewMatchers.withHint("Write answer here"));
        inputTag.perform(typeText("new a1"));
        // Confirm the dialog
        Espresso.onView(ViewMatchers.withText("OK")).perform(click());
        closeSoftKeyboard();

        Espresso.onView(ViewMatchers.withText("new q1")).check(matches(ViewMatchers.isDisplayed()));
        //confirm they got changed
        onView(withText("new q1")).perform(click());
        onView(withText("new a1")).perform(click());
    }

    // Creates a flashcard set and Inserts a single flashcard into it
    private void insertFlashcard() {

        try {
            Thread.sleep(2500);
        }catch (InterruptedException e){
            e.printStackTrace(); }

        //Open flashcards section
       // onView(withId(R.id.btnOpenFlashcards)).perform(click());
        onView(withText("Flashcards")).perform(click());

        onView(withId(R.id.btnCreateFlashcard)).check(matches(isDisplayed())).perform(click());

        try {
            Thread.sleep(500);
        }catch (InterruptedException e){
            e.printStackTrace(); }

        closeSoftKeyboard();
        //click to create new flashcard/flashcard set
        onView(withId(R.id.btnCreateSet)).perform(click());

        //  Type the flashcard set name and tag (optional)
        ViewInteraction inputName = Espresso.onView(ViewMatchers.withHint("Flashcard Set Name"));
        inputName.perform(typeText("Sample Flashcard Set"));

        ViewInteraction inputTag = Espresso.onView(ViewMatchers.withHint("#Tag (Optional)"));
        inputTag.perform(typeText("SampleTag"));
        // Confirm the dialog
        Espresso.onView(ViewMatchers.withText("OK")).perform(click());

        // Verify that the new set appears in the ListView
        Espresso.onView(ViewMatchers.withText("Sample Flashcard Set")).check(matches(ViewMatchers.isDisplayed()));
        onView((withText("Sample Flashcard Set"))).perform(click());

        onView(withId(R.id.editQuestion)).perform(typeText("q1"));
        onView(withId(R.id.editAnswer)).perform(typeText("a1"));
        closeSoftKeyboard();
        onView(withId(R.id.btnSaveFlashcard)).check(matches(isDisplayed()))   // Check if the button is displayed
                .check(matches(isEnabled()))    // Check if the button is enabled
                .perform(click());
    }

    private void loginToSystem() {

        onView(withId(R.id.buttonLogin)).perform(click());
        onView(withId(R.id.editTextEmail)).perform(typeText("alice@example.com"));
        onView(withId(R.id.editTextPassword)).perform(typeText("hashedPwd1"));
        closeSoftKeyboard();
        onView(withId(R.id.buttonLogin)).perform(click());

        //Leads to HomeActivity
    }

    private void signOut() {
        // Ensure we found the sign-out button
        onView(withId(R.id.btnSignOut)).perform(click());
    }


}
