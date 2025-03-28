package comp3350.examit.business;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.hsqldb.UserPersistenceHSQLDB;
import comp3350.examit.utils.TestUtils;

public class AccessUsers {
    private File tempDB;
    private UserPersistenceHSQLDB userDB;
    private UserSignUp userSignUp;

    @Before
    public void setUp() throws IOException {
        // Copy the test DB to a temporary file so tests run against a fresh DB instance.
        this.tempDB = TestUtils.copyDB();
        this.userDB = new UserPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
        // Use the business layer for registration.
        userSignUp = new UserSignUp(userDB);
    }

    @Test
    public void testAddAndRetrieveUser() {
        String userId = UUID.randomUUID().toString();
        // Create a new user.
        User user = new User("TestUser", "test@example.com", "hashedpassword");
        user.setUserId(userId);

        // Test adding user.
        boolean added = userDB.addUser(user);
        assertTrue("User should be added successfully", added);

        // Test retrieving user by email.
        User retrievedUser = userDB.getUserByEmail("test@example.com");
        assertNotNull("User should exist in DB", retrievedUser);
        assertEquals("Username should match", "TestUser", retrievedUser.getUsername());
        assertEquals("Email should match", "test@example.com", retrievedUser.getEmail());

        // Test existence checks.
        assertTrue("User should exist", userDB.checkUserExists("test@example.com"));
        assertTrue("Username should exist", userDB.checkUsernameExists("TestUser"));
    }

    @Test
    public void testNonExistentUserReturnsNull() {
        // Retrieving a user that does not exist should return null.
        User nonExistent = userDB.getUserByEmail("nonexistent@example.com");
        assertNull("User should not be found", nonExistent);
    }

    @Test
    public void testCheckUsernameExistsReturnsFalseForNonExistentUser() {
        // Check that a username that has not been added returns false.
        assertFalse("Username should not exist", userDB.checkUsernameExists("NonExistentUser"));
    }

    @Test
    public void testGetStudyMaterialsForUserReturnsEmptyListWhenNone() {
        // Create a new user without any study materials.
        String userId = UUID.randomUUID().toString();
        User user = new User("NoMaterials", "nomaterials@example.com", "hashedpass");
        user.setUserId(userId);
        // Add the user to the DB.
        boolean added = userDB.addUser(user);
        assertTrue("User should be added successfully", added);

        // Retrieve study materials for this user (expect an empty list).
        List<StudyMaterial> materials = userDB.getStudyMaterialsForUser(userId);
        assertNotNull("Materials list should not be null", materials);
        assertEquals("Materials list should be empty", 0, materials.size());
    }

    @Test
    public void testRegisterAndRetrieveUserAcrossSeams() {
        // Use the business layer's registration method.
        String signUpResult = userSignUp.registerUser("TestUser2", "testuser2@example.com", "Password123");
        assertTrue("Registration should be successful", signUpResult.contains("signed up successfully"));

        // Retrieve the user using the persistence layer.
        User retrievedUser = userDB.getUserByEmail("testuser2@example.com");
        assertNotNull("User should be retrieved from DB", retrievedUser);
        assertEquals("Username should match", "TestUser2", retrievedUser.getUsername());
        assertEquals("Email should match", "testuser2@example.com", retrievedUser.getEmail());
    }
    @Test
    public void testLoginAfterSignUpUsingRealDB() {
        // 1. Sign up the user using the real business layer
        String result = userSignUp.registerUser("IntegrationUser", "integration@example.com", "Secure123");
        assertTrue("User should be signed up successfully", result.contains("signed up successfully"));

        // 2. Create UserLogin with same DB
        UserLogin userLogin = new UserLogin(userDB);

        // 3. Test successful login
        String loginSuccess = userLogin.loginUser("integration@example.com", "Secure123");
        assertEquals("Login successful! Welcome, IntegrationUser.", loginSuccess);

        // 4. Test failed login with wrong password
        String loginFail = userLogin.loginUser("integration@example.com", "WrongPass");
        assertEquals("Incorrect password.", loginFail);

        // 5. Test login for a non-existent user
        String loginMissing = userLogin.loginUser("ghost@example.com", "whatever");
        assertEquals("User not found.", loginMissing);
    }


    @After
    public void tearDown() {
        // Delete the temporary DB file after tests finish.
        if (tempDB != null) {
            tempDB.delete();
        }
    }
}
