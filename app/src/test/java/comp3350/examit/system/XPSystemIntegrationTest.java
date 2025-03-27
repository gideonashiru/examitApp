package comp3350.examit.system;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;

import comp3350.examit.application.Services;
import comp3350.examit.application.UserSession;
import comp3350.examit.business.UserLogin;
import comp3350.examit.business.UserSignUp;
import comp3350.examit.objects.Student;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.persistence.hsqldb.UserPersistenceHSQLDB;
import comp3350.examit.presentation.UserProfileActivity;
import comp3350.examit.utils.TestUtils;

public class XPSystemIntegrationTest {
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
        
        // Register a test user
        userSignUp.registerUser("IntegrationXPUser", "integration_xp@example.com", "Password123!", "Student");
    }
    
    @Test
    public void testXPSystemIntegration() {
        // 1. Simulate user login
        String loginResult = userLogin.loginUser("integration_xp@example.com", "Password123!");
        assertTrue(loginResult.contains("Login successful"));
        
        // 2. Get the current user and set in session
        User user = userLogin.getUserByEmail("integration_xp@example.com");
        assertNotNull(user);
        UserSession.getInstance().setCurrentUser(user);
        
        // 3. Verify initial state
        assertEquals(1, user.getLevel());
        assertEquals(0, user.getExperiencePoints());
        assertEquals(0, user.getXpProgressPercent());
        assertEquals(0, user.getFlashcardsCreated());
        assertEquals(100, user.getXpForNextLevel());
        
        // 4. Simulate user creating flashcards
        for (int i = 0; i < 15; i++) {
            user.incrementFlashcardsCreated();
        }
        
        // 5. Verify XP after creating 15 flashcards (15 * 5 = 75 XP)
        assertEquals(1, user.getLevel());
        assertEquals(75, user.getExperiencePoints());
        assertEquals(75, user.getXpProgressPercent());
        assertEquals(15, user.getFlashcardsCreated());
        
        // 6. Save changes to database
        boolean updated = userPersistence.updateUserXPData(user);
        assertTrue(updated);
        
        // 7. Clear session and reload user to verify persistence
        UserSession.getInstance().logout();
        user = userLogin.getUserByEmail("integration_xp@example.com");
        
        // 8. Verify reloaded state
        assertEquals(1, user.getLevel());
        assertEquals(75, user.getExperiencePoints());
        assertEquals(75, user.getXpProgressPercent());
        assertEquals(15, user.getFlashcardsCreated());
        
        // 9. Add enough XP to level up
        user.incrementTestsCompleted();  // +20 XP (now at 95)
        user.incrementFlashcardsCreated(); // +5 XP (now at 100, should level up)
        
        // 10. Verify level up
        assertEquals(2, user.getLevel());
        assertEquals(0, user.getExperiencePoints());
        assertEquals(0, user.getXpProgressPercent());
        assertEquals(16, user.getFlashcardsCreated());
        assertEquals(1, user.getTestsCompleted());
        assertEquals(200, user.getXpForNextLevel()); // Level 2 needs 200 XP
        
        // 11. Save again and reload to verify persistence of level up
        updated = userPersistence.updateUserXPData(user);
        assertTrue(updated);
        
        // 12. Clear session and reload user
        UserSession.getInstance().logout();
        user = userLogin.getUserByEmail("integration_xp@example.com");
        
        // 13. Verify level up persisted
        assertEquals(2, user.getLevel());
        assertEquals(0, user.getExperiencePoints());
        assertEquals(16, user.getFlashcardsCreated());
        assertEquals(1, user.getTestsCompleted());
        
        // 14. Multiple level ups in one session
        // Add 190 XP to almost reach level 3
        user.addExperiencePoints(190);
        assertEquals(2, user.getLevel());
        assertEquals(190, user.getExperiencePoints());
        assertEquals(95, user.getXpProgressPercent()); // 190/200 = 95%
        
        // Complete multiple activities to trigger multiple level ups
        for (int i = 0; i < 10; i++) {
            user.incrementTestsCompleted(); // +20 XP per test, total +200 XP
        }
        
        // 15. Verify multiple level ups
        assertEquals(4, user.getLevel()); // Should have gone from level 2 to 4
        // Level 2→3 needs 200 XP, Level 3→4 needs 300 XP
        // 190 + 200 = 390; 390 - 200 = 190 (level 3); 190 - 300 = -110 (90 XP short of level 5)
        assertEquals(90, user.getExperiencePoints());
        assertEquals(11, user.getTestsCompleted());
        
        // 16. Save and verify persistence of multiple level ups
        updated = userPersistence.updateUserXPData(user);
        assertTrue(updated);
        
        UserSession.getInstance().logout();
        user = userLogin.getUserByEmail("integration_xp@example.com");
        
        assertEquals(4, user.getLevel());
        assertEquals(90, user.getExperiencePoints());
        assertEquals(11, user.getTestsCompleted());
    }
    
    @After
    public void tearDown() {
        // Clean up the test database
        this.tempDB.delete();
    }
} 