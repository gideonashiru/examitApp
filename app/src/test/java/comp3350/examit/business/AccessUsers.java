package comp3350.examit.business;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import comp3350.examit.objects.User;
import comp3350.examit.persistence.hsqldb.UserPersistenceHSQLDB;
import comp3350.examit.utils.TestUtils;

public class AccessUsers {
    private File tempDB;
    private UserPersistenceHSQLDB userDB;

    @Before
    public void setUp() throws IOException {
        // Copy test DB and instantiate persistence
        this.tempDB = TestUtils.copyDB();
        this.userDB = new UserPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
    }

    @Test
    public void testAddAndRetrieveUser() {
        String userId = UUID.randomUUID().toString();
        // Create a user instance using the consolidated User class.
        User user = new User("TestUser", "test@example.com", "hashedpassword");
        user.setUserId(userId);

        // Test adding user
        boolean added = userDB.addUser(user);
        assertTrue("User should be added successfully", added);

        // Test retrieving user by email
        User retrievedUser = userDB.getUserByEmail("test@example.com");
        assertNotNull("User should exist in DB", retrievedUser);
        assertEquals("Username should match", "TestUser", retrievedUser.getUsername());
        assertEquals("Email should match", "test@example.com", retrievedUser.getEmail());

        // Test existence checks
        assertTrue("User should exist", userDB.checkUserExists("test@example.com"));
        assertTrue("Username should exist", userDB.checkUsernameExists("TestUser"));
    }

    @After
    public void tearDown() {
        // Reset DB after test
        this.tempDB.delete();
    }
}
