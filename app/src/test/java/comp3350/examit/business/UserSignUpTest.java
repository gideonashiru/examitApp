package comp3350.examit.business;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.persistence.stubs.UserPersistenceStub;
import comp3350.examit.objects.User;

public class UserSignUpTest {
    private UserSignUp userSignUp;
    private UserPersistence persistenceStub; // Our stub implementing the persistence interface

    @Before
    public void setUp() {
        // Instantiate the stub persistence
        persistenceStub = new UserPersistenceStub();
        userSignUp = new UserSignUp(persistenceStub);
    }

    @Test
    public void testAllFieldsRequired() {
        String result = userSignUp.registerUser("", "test@example.com", "password123");
        assertEquals("All fields are required.", result);

        result = userSignUp.registerUser("Test", "", "password123");
        assertEquals("All fields are required.", result);

        result = userSignUp.registerUser("Test", "test@example.com", "");
        assertEquals("All fields are required.", result);
    }

    @Test
    public void testInvalidEmailFormat() {
        String result = userSignUp.registerUser("Test", "invalidemail", "password123");
        assertEquals("Invalid email format. Please enter a valid email address.", result);

        result = userSignUp.registerUser("Test", "testexample.com", "password123");
        assertEquals("Invalid email format. Please enter a valid email address.", result);
    }

    @Test
    public void testPasswordLength() {
        String result = userSignUp.registerUser("Test", "test@example.com", "123");
        assertEquals("Password must be at least 6 characters long and should contain at least one digit and one lowercase letter.", result);
    }

    @Test
    public void testDuplicateEmail() {
        // First sign-up should succeed
        String result = userSignUp.registerUser("Ali", "ali@example.com", "Password123@");
        assertEquals("User signed up successfully!", result);

        // Second sign-up with the same email should fail
        result = userSignUp.registerUser("Ali2", "ali@example.com", "Password1234@");
        assertEquals("Email is already registered.", result);
    }

    @Test
    public void testValidSignUp() {
        String result = userSignUp.registerUser("TestUser", "test@example.com", "Password123@");
        assertEquals("User signed up successfully!", result);
    }
}
