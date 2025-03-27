package comp3350.examit.objects;

import static org.junit.Assert.*;
import org.junit.Test;

public class UserTest {

    @Test
    public void testUserIdGeneration() {
        // Create a user instance using the consolidated User class.
        User user = new User("Aydin", "Aydin@example.com", "hashedPassword");
        // Verify that a userId was generated
        assertNotNull("User ID should not be null", user.getUserId());
        assertFalse("User ID should not be empty", user.getUserId().isEmpty());
    }

    @Test
    public void testUniqueUserIds() {
        User user1 = new User("Rob", "Rob@example.com", "pass1");
        User user2 = new User("Bob", "bob@example.com", "pass2");
        // Check that each user has a unique userId
        assertNotEquals("User IDs should be unique", user1.getUserId(), user2.getUserId());
    }

    @Test
    public void testStudyMaterialsForUsers() {
        // Create a user instance.
        User user1 = new User("Ronald", "Ronald@example.com", "password123");

        // Verify that the studyMaterials list is initialized (should not be null) and empty initially.
        assertNotNull("Study materials list should be initialized", user1.getStudyMaterials());
        assertEquals("Study materials list should be empty initially", 0, user1.getStudyMaterials().size());

        // Create a study material instance.
        StudyMaterial sm1 = new StudyMaterial("SM001", user1.getUserId(), "Biology Flashcards", 1);
        // Add the study material to the user.
        user1.addStudyMaterial(sm1);

        // Verify that the list now contains one item and that sm1 is at index 0.
        assertEquals("Study materials list should contain one item", 1, user1.getStudyMaterials().size());
        assertEquals("The added study material should be at index 0", sm1, user1.getStudyMaterials().get(0));

        // Create and add another study material.
        StudyMaterial sm2 = new StudyMaterial("SM002", user1.getUserId(), "Chemistry Flashcards", 1);
        user1.addStudyMaterial(sm2);

        // Verify that the list now contains two items and that sm2 is at index 1.
        assertEquals("Study materials list should contain two items", 2, user1.getStudyMaterials().size());
        assertEquals("The added study material should be at index 1", sm2, user1.getStudyMaterials().get(1));
    }
}
