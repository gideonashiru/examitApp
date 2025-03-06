package comp3350.examit.tests.objects;

import static org.junit.Assert.*;
import org.junit.Test;

import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Teacher;
import comp3350.examit.objects.Student;
import comp3350.examit.objects.User;

public class UserTest {

    @Test
    public void testTeacherGetUserType() {
        User user = new Teacher("Aydin", "Aydin@example.com", "hashedPassword");
        // Check that getUserType() returns "Teacher"
        assertEquals("Teacher", user.getUserType());
        // Verify that a userId was generated
        assertNotNull(user.getUserId());
        assertFalse(user.getUserId().isEmpty());
    }

    @Test
    public void testStudentGetUserType() {
        User user = new Student("Rayan", "Rayan@example.com", "hashedPassword");
        // Check that getUserType() returns "Student"
        assertEquals("Student", user.getUserType());
        // Verify that a userId was generated
        assertNotNull(user.getUserId());
        assertFalse(user.getUserId().isEmpty());
    }

    @Test
    public void testUniqueUserIds() {
        Teacher teacher1 = new Teacher("Rob", "Rob@example.com", "pass1");
        Teacher teacher2 = new Teacher("Bob", "bob@example.com", "pass2");
        // Check that each user has a unique userId
        assertNotEquals(teacher1.getUserId(), teacher2.getUserId());
    }

    @Test
    public void testStudyMaterialsForUsers() {
        // Create a concrete user instance using StudentTwo
        Student user1 = new Student("Ronald", "Ronald@example.com", "password123");

        // Verify that the studyMaterials list is initialized (should not be null)
        assertNotNull("Study materials list should be initialized", user1.getStudyMaterials());
        // And it should be empty initially
        assertEquals("Study materials list should be empty initially", 0, user1.getStudyMaterials().size());

        // Create a study material instance
        StudyMaterial sm1 = new StudyMaterial("SM001", "Ronald","SM001", 1);

        // Add the study material to the user
        user1.addStudyMaterial(sm1);

        // Verify that the list now contains one item
        assertEquals("Study materials list should contain one item", 1, user1.getStudyMaterials().size());
        // And that the study material we added is indeed in the list at index 0
        assertEquals("The added study material should be at index 0", sm1, user1.getStudyMaterials().get(0));

        StudyMaterial sm2 = new StudyMaterial("SM001", "Ronald", "SM001", 1);

        user1.addStudyMaterial(sm2);

        // Verify that the list now contains one item
        assertEquals("Study materials list should contain Two item", 2, user1.getStudyMaterials().size());
        // And that the study material we added is indeed in the list at index 0
        assertEquals("The added study material should be at index 0", sm2, user1.getStudyMaterials().get(1));

    }
}

