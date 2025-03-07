package comp3350.examit.business;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import comp3350.examit.objects.Student;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.hsqldb.UserPersistenceHSQLDB;
import comp3350.examit.utils.TestUtils;

import static org.junit.Assert.*;

public class AccessUsers {
    private File tempDB;
    private UserPersistenceHSQLDB userDB;

    @Before
    public void setUp() throws IOException {
        this.tempDB = TestUtils.copyDB(); // Copy test DB
        this.userDB = new UserPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
    }

    @Test
    public void testAddAndRetrieveUser() {
        String userId = UUID.randomUUID().toString();
        User user = new Student("TestUser", "test@example.com", "hashedpassword");
        user.setUserId(userId);

        // Test adding user
        boolean added = userDB.addUser(user);
        assertTrue("User should be added successfully", added);

        // Test retrieving user by email
        User retrievedUser = userDB.getUserByEmail("test@example.com");
        assertNotNull("User should exist in DB", retrievedUser);
        assertEquals("Username should match", "TestUser", retrievedUser.getUsername());
        assertEquals("Email should match", "test@example.com", retrievedUser.getEmail());
        assertEquals("User type should be Student", "Student", retrievedUser.getUserType());

        // Test check user existence
        assertTrue("User should exist", userDB.checkUserExists("test@example.com"));
        assertTrue("Username should exist", userDB.checkUsernameExists("TestUser"));
    }

    @After
    public void tearDown() {
        this.tempDB.delete(); // Reset DB after test
    }
}
