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
import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;


import static org.hamcrest.Matchers.anything;

import org.junit.Rule;
import org.junit.Test;
import org.junit.After;

import androidx.test.ext.junit.rules.ActivityScenarioRule;


@RunWith(AndroidJUnit4.class)
public class MocktestAcceptanceTest {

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
    public void testMocktests() {
        //alice already has flashcards stored in the db
        loginToSystem();
        //new tests
        createMocktest();
        takeTest();

        pressBack(); // back to homepage
        signOut();
    }

    private void takeTest() {

        try {
            Thread.sleep(2500);
        }catch (InterruptedException e){
            e.printStackTrace(); }

        onData(anything()).inAdapterView(withId(R.id.mocktests)).atPosition(0).perform(click());
        onView(withId(R.id.btnTakeMocktest)).perform(click());

        onView(withText("test q1 ?")).perform(click());

        for (int i = 1; i < 6; i++) {
            onView((withText("test q" + i + " ?"))).perform(click());
            onView(withText("a" + i)).perform(click());
            Espresso.onView(ViewMatchers.withText("SUBMIT")).perform(click());
        }
        onView(withId(R.id.btnSubmitTest)).perform(click());
        Espresso.onView(ViewMatchers.withText("OK")).perform(click());
    }

    private void createMocktest() {

        try {
            Thread.sleep(2500);
        }catch (InterruptedException e){
            e.printStackTrace(); }

        // opens mocktest feature
        onView(withId(R.id.buttonMocktest)).perform(click());
        onView(withId(R.id.btnCreateMocktest)).perform(click());

        try {
            Thread.sleep(1000);
        }catch (InterruptedException e){
            e.printStackTrace(); }

        //  Type the mocktest set name and tag (optional)
        ViewInteraction inputName = Espresso.onView(ViewMatchers.withHint("Mock Test Name"));
        inputName.perform(typeText("Sample Mocktest"));

        ViewInteraction inputTag = Espresso.onView(ViewMatchers.withHint("#Tag (Optional)"));
        inputTag.perform(typeText("SampleTag"));
        // Confirm the dialog
        Espresso.onView(ViewMatchers.withText("OK")).perform(click());
        closeSoftKeyboard();

        Espresso.onView(ViewMatchers.withText("Flashcards for Test")).check(matches(ViewMatchers.isDisplayed()));
        onView((withText("Flashcards for Test"))).perform(click());

        onView(withId(R.id.btnOpenFlashcardSet)).perform(click());
        pressBack();
        onView(withId(R.id.btnTurnFcSettoTest)).perform(click());
        Espresso.onView(ViewMatchers.withText("OK")).perform(click());
        onView(withId(R.id.btnDoneCrtgTest)).perform(click());
        //pressBack();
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
