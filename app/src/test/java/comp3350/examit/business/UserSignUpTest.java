package comp3350.examit.business;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import comp3350.examit.business.UserSignUp;
import comp3350.examit.persistence.UserPersistence;  // The interface type
import comp3350.examit.persistence.stubs.UserPersistenceStub;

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
        assertEquals("Invalid email format. Please enter a valid email address.", result);

        result = userSignUp.registerUser("Test", "testexample.com", "password123", "Student");
        assertEquals("Invalid email format. Please enter a valid email address.", result);
    }

    @Test
    public void testPasswordLength() {
        String result = userSignUp.registerUser("Test", "test@example.com", "123", "Student");
        assertEquals("Password is too weak. It must be at least 8 characters long, contain at least one uppercase letter, one lowercase letter, one digit, and one special character.", result);
    }

    @Test
    public void testDuplicateEmail() {
        // First sign-up should succeed
        String result = userSignUp.registerUser("Ali", "ali@example.com", "Password123@", "Student");
        assertEquals("Student signed up successfully!", result);

        // Second sign-up with the same email should fail
        result = userSignUp.registerUser("Ali2", "ali@example.com", "Password1234@", "Student");
        assertEquals("Email is already registered.", result);
    }

    @Test
    public void testInvalidUserType() {
        String result = userSignUp.registerUser("Test", "test@example.com", "Password123@", "Admin");
        assertEquals("Error: Invalid user type.", result);
    }

    @Test
    public void testValidStudentSignUp() {
        String result = userSignUp.registerUser("StudentName", "student@example.com", "Password123@", "Student");
        assertEquals("Student signed up successfully!", result);
    }

    @Test
    public void testValidTeacherSignUp() {
        String result = userSignUp.registerUser("TeacherName", "teacher@example.com", "securePass123@", "Teacher");
        assertEquals("Teacher signed up successfully!", result);
    }
}
