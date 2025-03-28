package comp3350.examit.objects;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class UserXPSystemTest {
    private Student testUser;
    
    @Before
    public void setUp() {
        // Create a new student for testing the XP system
        testUser = new Student("TestUser", "test@example.com", "password123");
    }
    
    @Test
    public void testInitialXPValues() {
        // Test that a new user starts with correct initial XP values
        assertEquals(0, testUser.getExperiencePoints());
        assertEquals(1, testUser.getLevel());
    }
    
    @Test
    public void testAddExperiencePoints() {
        // Test adding XP without leveling up
        testUser.addExperiencePoints(50);
        assertEquals(50, testUser.getExperiencePoints());
        assertEquals(1, testUser.getLevel());
        
        // Test adding more XP, still without leveling up
        testUser.addExperiencePoints(30);
        assertEquals(80, testUser.getExperiencePoints());
        assertEquals(1, testUser.getLevel());
    }
    
    @Test
    public void testLevelUp() {
        // Test adding enough XP to level up once
        testUser.addExperiencePoints(120);
        assertEquals(20, testUser.getExperiencePoints()); // 120 - 100 = 20 XP remaining after level up
        assertEquals(2, testUser.getLevel());
        
        // Test multiple level ups
        testUser.addExperiencePoints(200); // Should level up from 2 to 3 (needs 200 XP) and have 20 XP left
        assertEquals(20, testUser.getExperiencePoints());
        assertEquals(3, testUser.getLevel());
    }
    
    @Test
    public void testXPForNextLevel() {
        // Level 1 needs 100 XP to reach level 2
        assertEquals(100, testUser.getXpForNextLevel());
        
        // Level up once and check next level requirement
        testUser.addExperiencePoints(100);
        assertEquals(2, testUser.getLevel());
        assertEquals(200, testUser.getXpForNextLevel()); // Level 2 needs 200 XP to reach level 3
    }
    
    @Test
    public void testXPProgressPercent() {
        // Test 0 XP = 0%
        assertEquals(0, testUser.getXpProgressPercent());
        
        // Test 50 XP = 50% of level 1
        testUser.addExperiencePoints(50);
        assertEquals(50, testUser.getXpProgressPercent());
        
        // Test 75 XP = 75% of level 1
        testUser.addExperiencePoints(25);
        assertEquals(75, testUser.getXpProgressPercent());
        
        // Level up and test percentage at new level
        testUser.addExperiencePoints(25); // Now at level 2 with 0 XP
        assertEquals(0, testUser.getXpProgressPercent());
        
        // Test 100 XP at level 2 = 50%
        testUser.addExperiencePoints(100);
        assertEquals(50, testUser.getXpProgressPercent());
    }
    
    @Test
    public void testStudyMaterialXPRewards() {
        // Create a study material and check XP awarded
        StudyMaterial flashcard = new StudyMaterial("test-id", testUser.getUserId(), "Test Flashcard", 1);
        testUser.addStudyMaterial(flashcard);
        assertEquals(5, testUser.getExperiencePoints());
        
        // Test different study material types
        StudyMaterial studyGuide = new StudyMaterial("test-id2", testUser.getUserId(), "Test Guide", 2);
        testUser.addStudyMaterial(studyGuide);
        assertEquals(20, testUser.getExperiencePoints()); // 5 + 15 = 20
        
        StudyMaterial mockTest = new StudyMaterial("test-id3", testUser.getUserId(), "Test Exam", 3);
        testUser.addStudyMaterial(mockTest);
        assertEquals(40, testUser.getExperiencePoints()); // 20 + 20 = 40
    }
} 