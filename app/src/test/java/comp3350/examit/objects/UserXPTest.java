package comp3350.examit.objects;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class UserXPTest {

    private User user;
    
    @Mock
    private StudyMaterial mockFlashcard;
    
    @Mock
    private StudyMaterial mockStudyGuide;
    
    @Mock
    private StudyMaterial mockMockTest;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        user = new User("TestUser", "test@example.com", "password123");
        
        // Setup mock study materials with different types
        when(mockFlashcard.getType()).thenReturn(1);  // Flashcard
        when(mockStudyGuide.getType()).thenReturn(2); // Study guide
        when(mockMockTest.getType()).thenReturn(3);   // Mock test
    }

    @Test
    public void testInitialXPAndLevel() {
        // A new user should start with 0 XP at level 1
        assertEquals("Initial XP should be 0", 0, user.getExperiencePoints());
        assertEquals("Initial level should be 1", 1, user.getLevel());
    }

    @Test
    public void testAddExperiencePoints() {
        // Add some XP points
        user.addExperiencePoints(50);
        assertEquals("User should have 50 XP", 50, user.getExperiencePoints());
        assertEquals("User should still be level 1", 1, user.getLevel());
        
        // Add more points to trigger level up
        user.addExperiencePoints(60);
        assertEquals("User should have 10 XP after leveling up", 10, user.getExperiencePoints());
        assertEquals("User should be level 2", 2, user.getLevel());
    }

    @Test
    public void testLevelUpWithExactXP() {
        // Add exactly enough XP to level up
        user.addExperiencePoints(100);
        assertEquals("User should have 0 XP after leveling up", 0, user.getExperiencePoints());
        assertEquals("User should be level 2", 2, user.getLevel());
    }

    @Test
    public void testMultipleLevelUps() {
        // Add enough XP for multiple level ups
        user.addExperiencePoints(350); // Level 1->2->3 with 50 XP remaining
        assertEquals("User should have 50 XP after multiple level ups", 50, user.getExperiencePoints());
        assertEquals("User should be level 3", 3, user.getLevel());
    }

    @Test
    public void testXPForNextLevel() {
        assertEquals("XP required for level 2 should be 100", 100, user.getXpForNextLevel());
        
        // Level up the user
        user.addExperiencePoints(100);
        assertEquals("User should be level 2", 2, user.getLevel());
        assertEquals("XP required for level 3 should be 200", 200, user.getXpForNextLevel());
    }

    @Test
    public void testXPProgressPercent() {
        // At 0 XP
        assertEquals("XP progress should be 0%", 0, user.getXpProgressPercent());
        
        // At 50 XP (50% of level 1)
        user.addExperiencePoints(50);
        assertEquals("XP progress should be 50%", 50, user.getXpProgressPercent());
        
        // Level up to level 2 with 20 XP (10% of level 2)
        user.addExperiencePoints(70); // Level up with 20 XP remaining
        assertEquals("XP progress should be 10%", 10, user.getXpProgressPercent());
    }

    @Test
    public void testXPRewardsForStudyMaterials() {
        // Add a flashcard (should reward 5 XP)
        user.addStudyMaterial(mockFlashcard);
        assertEquals("User should have 5 XP after adding a flashcard", 5, user.getExperiencePoints());
        
        // Add a study guide (should reward 15 XP)
        user.addStudyMaterial(mockStudyGuide);
        assertEquals("User should have 20 XP after adding a study guide", 20, user.getExperiencePoints());
        
        // Add a mock test (should reward 20 XP)
        user.addStudyMaterial(mockMockTest);
        assertEquals("User should have 40 XP after adding a mock test", 40, user.getExperiencePoints());
    }

    @Test
    public void testNullStudyMaterial() {
        int initialXP = user.getExperiencePoints();
        user.addStudyMaterial(null);
        assertEquals("XP should not change when adding null study material", initialXP, user.getExperiencePoints());
    }

    @Test
    public void testUnknownStudyMaterialType() {
        // Setup mock with unknown type
        StudyMaterial unknownType = mock(StudyMaterial.class);
        when(unknownType.getType()).thenReturn(999); // Unknown type
        
        int initialXP = user.getExperiencePoints();
        user.addStudyMaterial(unknownType);
        assertEquals("XP should not increase for unknown study material types", initialXP, user.getExperiencePoints());
    }
} 