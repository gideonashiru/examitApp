package comp3350.examit.systemTests;

import org.junit.runner.RunWith;
import org.junit.Before;

import java.io.File;
import java.io.IOException;

import comp3350.examit.R;
import comp3350.examit.persistence.hsqldb.PersistenceException;
import comp3350.examit.presentation.HomeActivity;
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
import static androidx.test.espresso.action.ViewActions.doubleClick;
import static androidx.test.espresso.action.ViewActions.scrollTo;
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
public class RatingAcceptanceTest {

    @Rule
    public ActivityScenarioRule<HomePageActivity> activityRule = new ActivityScenarioRule<>(HomePageActivity.class);

    @Test
    public void testRatings(){

        loginToSystem();
        waitForRender(2500);

        onView(withId(R.id.buttonListTest)).perform(click());
        waitForRender(1500);


        // click the flashcards for test item to open it (notice the rating before)
        Espresso.onView(ViewMatchers.withText("Flashcards for Test")).check(matches(ViewMatchers.isDisplayed()));
        onView(withText("Flashcards for Test")).perform(doubleClick());
        waitForRender(500);
        // Rate the above item
        onView(withId(R.id.ratingBar)).perform(click());
        pressBack();

        // see that rating is changed
        waitForRender(1500);

        pressBack();
        signOut();
    }

    private void waitForRender(int val){
        try {
            Thread.sleep(val);
        }catch (InterruptedException e){
            e.printStackTrace(); }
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
        activityRule.getScenario().close();
    }

}
