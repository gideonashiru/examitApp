package comp3350.examit.system;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;

import comp3350.examit.application.Services;
import comp3350.examit.business.UserLogin;
import comp3350.examit.business.UserSignUp;
import comp3350.examit.objects.Student;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.persistence.hsqldb.UserPersistenceHSQLDB;
import comp3350.examit.utils.TestUtils;

import static org.junit.Assert.*;

public class XPSystemTest {
    private File tempDB;
    private UserPersistence userPersistence;
    private UserSignUp userSignUp;
    private UserLogin userLogin;
    
    @Before
    public void setUp() throws IOException {
        // Set up a clean test database
        this.tempDB = TestUtils.copyDB();
        userPersistence = new UserPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
        
        // Initialize business logic classes
        userSignUp = new UserSignUp(userPersistence);
        userLogin = new UserLogin(userPersistence);
        
        // Register test users
        userSignUp.registerUser("XPSystemUser", "xp_system@example.com", "Password123!", "Student");
    }
    
    @Test
    public void testCompleteUserXPWorkflow() {
        // 1. User logs in
        String loginResult = userLogin.loginUser("xp_system@example.com", "Password123!");
        assertTrue(loginResult.contains("Login successful"));
        
        // 2. Get the current user
        User currentUser = userLogin.getUserByEmail("xp_system@example.com");
        assertNotNull(currentUser);
        
        // Verify initial XP state
        assertEquals(1, currentUser.getLevel());
        assertEquals(0, currentUser.getExperiencePoints());
        
        // 3. User creates flashcards (earns XP)
        for (int i = 0; i < 10; i++) {
            currentUser.incrementFlashcardsCreated();
        }
        
        // Verify XP after creating 10 flashcards (10 * 5 = 50 XP)
        assertEquals(1, currentUser.getLevel());  // Still level 1
        assertEquals(50, currentUser.getExperiencePoints());
        assertEquals(10, currentUser.getFlashcardsCreated());
        
        // 4. User completes tests (earns more XP)
        for (int i = 0; i < 3; i++) {
            currentUser.incrementTestsCompleted();
        }
        
        // Verify XP after completing 3 tests (50 + 3 * 20 = 110 XP, should level up)
        assertEquals(2, currentUser.getLevel());  // Leveled up to 2
        assertEquals(10, currentUser.getExperiencePoints());  // 110 - 100 = 10 XP remaining
        assertEquals(3, currentUser.getTestsCompleted());
        
        // 5. Save user state to database
        boolean updated = userPersistence.updateUserXPData(currentUser);
        assertTrue(updated);
        
        // 6. Log out and log back in
        currentUser = null;
        loginResult = userLogin.loginUser("xp_system@example.com", "Password123!");
        assertTrue(loginResult.contains("Login successful"));
        
        // 7. Verify XP state is preserved
        currentUser = userLogin.getUserByEmail("xp_system@example.com");
        assertEquals(2, currentUser.getLevel());
        assertEquals(10, currentUser.getExperiencePoints());
        assertEquals(10, currentUser.getFlashcardsCreated());
        assertEquals(3, currentUser.getTestsCompleted());
        
        // 8. User creates a study guide (earns more XP)
        currentUser.incrementStudyGuidesCreated();
        
        // Verify XP after creating a study guide (10 + 15 = 25 XP)
        assertEquals(2, currentUser.getLevel());
        assertEquals(25, currentUser.getExperiencePoints());
        assertEquals(1, currentUser.getStudyGuidesCreated());
        
        // 9. User completes more tests to reach next level
        for (int i = 0; i < 9; i++) {
            currentUser.incrementTestsCompleted();
        }
        
        // Verify level up (25 + 9 * 20 = 205 XP, should level up again)
        assertEquals(3, currentUser.getLevel());
        assertEquals(5, currentUser.getExperiencePoints());  // 205 - 200 = 5 XP remaining
        assertEquals(12, currentUser.getTestsCompleted());
        
        // 10. Save and verify persistence again
        updated = userPersistence.updateUserXPData(currentUser);
        assertTrue(updated);
        
        currentUser = null;
        currentUser = userLogin.getUserByEmail("xp_system@example.com");
        assertEquals(3, currentUser.getLevel());
        assertEquals(5, currentUser.getExperiencePoints());
        assertEquals(10, currentUser.getFlashcardsCreated());
        assertEquals(12, currentUser.getTestsCompleted());
        assertEquals(1, currentUser.getStudyGuidesCreated());
    }
    
    @After
    public void tearDown() {
        // Clean up the test database
        this.tempDB.delete();
    }
} 