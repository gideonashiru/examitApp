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
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;

import static org.hamcrest.Matchers.anything;

import org.junit.Rule;
import org.junit.Test;
import org.junit.After;

import androidx.test.ext.junit.rules.ActivityScenarioRule;


@RunWith(AndroidJUnit4.class)
public class FoldersAcceptanceTest {
    @Rule
    public ActivityScenarioRule<HomePageActivity> activityRule = new ActivityScenarioRule<>(HomePageActivity.class);


    @Test
    public void testFoldersFeature(){
        loginToSystem();
        waitForRender(2500);
        onView(withId(R.id.buttonFolder)).perform(click());
        onView((withText("study"))).perform(click());
        waitForRender(500);
        onView(withId(R.id.OpenFolder)).perform(click());
        waitForRender(500);
        onData(anything()).inAdapterView(withId(R.id.viewFolderStudyMaterial)) // Target the ListView
                .atPosition(0) // Select the first item (index 0)
                .perform(click());
        onView(withId(R.id.OpenMaterial)).perform(click());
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
