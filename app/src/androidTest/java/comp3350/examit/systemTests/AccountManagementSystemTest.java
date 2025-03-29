package comp3350.examit.systemTests;



import comp3350.examit.R;
import static androidx.test.espresso.Espresso.closeSoftKeyboard;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;


import static org.hamcrest.CoreMatchers.anything;

import androidx.test.filters.LargeTest;
import androidx.test.rule.ActivityTestRule;
import androidx.test.runner.AndroidJUnit4;

import comp3350.examit.presentation.HomePageActivity;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class AccountManagementSystemTest {

    @Rule
    public ActivityTestRule<HomePageActivity> activityRule = new ActivityTestRule<>(HomePageActivity.class);

    @Test
    public void testSignUpAndLoginWorkflow() {
        // 1. On HomePageActivity, click the "Sign Up" button.
        onView(withId(R.id.buttonSignUp)).perform(click());

        // 2. On the SignUpActivity, fill out the sign-up form.
        onView(withId(R.id.editTextUsername)).perform(typeText("TestUser"));
        onView(withId(R.id.editTextEmail)).perform(typeText("testuser@example.com"));
        onView(withId(R.id.editTextPassword)).perform(typeText("Password123"));
        onView(withId(R.id.editTextConfirmPassword)).perform(typeText("Password123"));
        closeSoftKeyboard();

        // 3. Submit the sign-up form.
        onView(withId(R.id.buttonSignUp)).perform(click());

        // 4. Check that the sign-up was successful.
        onView(withId(R.id.textViewResult))
                .check(matches(withText("User signed up successfully!")));

        // 5. Navigate back to the home page (or LoginActivity if that's your flow).
        pressBack();

        // 6. On HomePageActivity, click the "Login" button.
        onView(withId(R.id.buttonLogin)).perform(click());

        try {
            Thread.sleep(1500);
        }catch (InterruptedException e){
            e.printStackTrace(); }

        // 7. On the LoginActivity, fill out the login form.
        onView(withId(R.id.editTextEmail)).perform(typeText("testuser@example.com"));
        onView(withId(R.id.editTextPassword)).perform(typeText("Password123"));
        closeSoftKeyboard();

        // 8. Click the "Login" button.
        onView(withId(R.id.buttonLogin)).perform(click());

        // 9. Verify that login was successful by checking for a welcome message.
        onView(withId(R.id.textViewResult))
                .check(matches(withText("Login successful! Welcome, TestUser.")));
    }
}
