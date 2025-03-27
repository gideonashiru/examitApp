package comp3350.examit.persistence;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;

import comp3350.examit.objects.Student;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.hsqldb.UserPersistenceHSQLDB;
import comp3350.examit.utils.TestUtils;

import static org.junit.Assert.*;

public class UserXPPersistenceTest {
    private File tempDB;
    private UserPersistenceHSQLDB userDB;

    @Before
    public void setUp() throws IOException {
        this.tempDB = TestUtils.copyDB(); // Copy test DB
        this.userDB = new UserPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
    }

    @Test
    public void testAddUserWithXPData() {
        // Create a user with XP data
        Student testUser = new Student("XPUser", "xp@example.com", "password123");
        
        // Add some XP and activities
        testUser.addExperiencePoints(150); // Should be at level 2 with 50 XP
        testUser.incrementFlashcardsCreated(); // +1 flashcard, +5 XP
        testUser.incrementTestsCompleted(); // +1 test, +20 XP
        testUser.incrementStudyGuidesCreated(); // +1 study guide, +15 XP
        
        // Add user to database
        boolean added = userDB.addUser(testUser);
        assertTrue("User should be added successfully", added);
        
        // Retrieve user and verify XP data is persisted
        User retrievedUser = userDB.getUserByEmail("xp@example.com");
        assertNotNull("User should exist in DB", retrievedUser);
        
        // Verify XP data matches
        assertEquals("Level should match", 2, retrievedUser.getLevel());
        assertEquals("XP should match", 90, retrievedUser.getExperiencePoints()); // 50 + 5 + 20 + 15 = 90
        assertEquals("Flashcards created should match", 1, retrievedUser.getFlashcardsCreated());
        assertEquals("Tests completed should match", 1, retrievedUser.getTestsCompleted());
        assertEquals("Study guides created should match", 1, retrievedUser.getStudyGuidesCreated());
    }
    
    @Test
    public void testUpdateUserXPData() {
        // Create and add initial user
        Student testUser = new Student("UpdateXP", "update_xp@example.com", "password123");
        userDB.addUser(testUser);
        
        // Retrieve the user, update XP, and save back to database
        User retrievedUser = userDB.getUserByEmail("update_xp@example.com");
        assertNotNull("User should exist in DB", retrievedUser);
        
        // Update user XP data
        retrievedUser.addExperiencePoints(250);
        retrievedUser.incrementFlashcardsCreated();
        retrievedUser.incrementFlashcardsCreated();
        retrievedUser.incrementTestsCompleted();
        
        // Update the user in the database
        boolean updated = userDB.updateUserXPData(retrievedUser);
        assertTrue("User XP data should be updated successfully", updated);
        
        // Retrieve the updated user and verify XP data
        User updatedUser = userDB.getUserByEmail("update_xp@example.com");
        assertNotNull("User should still exist in DB", updatedUser);
        
        // Verify XP data is updated
        assertEquals("Level should be updated", 3, updatedUser.getLevel()); // Level up twice
        assertEquals("XP should be updated", 50, updatedUser.getExperiencePoints()); // 250 + 5 + 5 + 20 - 100 - 200 = 50
        assertEquals("Flashcards created should be updated", 2, updatedUser.getFlashcardsCreated());
        assertEquals("Tests completed should be updated", 1, updatedUser.getTestsCompleted());
        assertEquals("Study guides created should remain 0", 0, updatedUser.getStudyGuidesCreated());
    }
    
    @After
    public void tearDown() {
        this.tempDB.delete(); // Reset DB after test
    }
} 