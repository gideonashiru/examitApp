package comp3350.srsys.tests.business;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import comp3350.srsys.business.UserSignUp;
import comp3350.srsys.persistence.UserPersistence;  // The interface type
import comp3350.srsys.persistence.stubs.UserPersistenceStub;

public class UserSignUpTest {
    private UserSignUp userSignUp;
    private UserPersistence persistenceStub; // Our stub implementing the persistence interface

    @Before
    public void setUp() {
        // Instantiate the stub persistence
        persistenceStub = new UserPersistenceStub();
        // Optionally, if your stub uses a static list, clear it here:
        // ((UserPersistenceStub)persistenceStub).reset();  // if you add such a method
        // Inject the stub into UserSignUp
        userSignUp = new UserSignUp(persistenceStub);
    }

    @Test
    public void testAllFieldsRequired() {
        String result = userSignUp.registerUser("", "test@example.com", "password123", "Student");
        assertEquals("All fields are required.", result);

        result = userSignUp.registerUser("Test", "", "password123", "Student");
        assertEquals("All fields are required.", result);

        result = userSignUp.registerUser("Test", "test@example.com", "", "Student");
        assertEquals("All fields are required.", result);
    }

    @Test
    public void testInvalidEmailFormat() {
        String result = userSignUp.registerUser("Test", "invalidemail", "password123", "Student");
        assertEquals("Invalid email format.", result);

        result = userSignUp.registerUser("Test", "testexample.com", "password123", "Student");
        assertEquals("Invalid email format.", result);
    }

    @Test
    public void testPasswordLength() {
        String result = userSignUp.registerUser("Test", "test@example.com", "123", "Student");
        assertEquals("Password must be at least 6 characters long.", result);
    }

    @Test
    public void testDuplicateEmail() {
        // First sign-up should succeed
        String result = userSignUp.registerUser("Ali", "ali@example.com", "password123", "Student");
        assertEquals("Student signed up successfully!", result);

        // Second sign-up with the same email should fail
        result = userSignUp.registerUser("Ali2", "ali@example.com", "password1234", "Student");
        assertEquals("Email is already registered.", result);
    }

    @Test
    public void testInvalidUserType() {
        String result = userSignUp.registerUser("Test", "test@example.com", "password123", "Admin");
        assertEquals("Error: Invalid user type.", result);
    }

    @Test
    public void testValidStudentSignUp() {
        String result = userSignUp.registerUser("StudentName", "student@example.com", "password123", "Student");
        assertEquals("Student signed up successfully!", result);
    }

    @Test
    public void testValidTeacherSignUp() {
        String result = userSignUp.registerUser("TeacherName", "teacher@example.com", "securePass", "Teacher");
        assertEquals("Teacher signed up successfully!", result);
    }
}
