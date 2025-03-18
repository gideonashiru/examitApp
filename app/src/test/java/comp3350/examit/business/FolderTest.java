package comp3350.examit.business;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.ArrayList;

import comp3350.examit.objects.Student;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Tag;
import comp3350.examit.objects.User;
import comp3350.examit.utilities.PasswordManager;

public class FolderTest {

    @Test
    public void testConstructor() {
        // 1. Create a User
        User user1 = new Student("Tom", "x@gmail.com", PasswordManager.hashPassword("password123"));

        // 2. Create StudyMaterial #1 (a StudyGuide) with ID = "Incompleteness"
        // Now using the new constructor: (id, owner, title, content)
        StudyMaterial SM1 = new StudyGuide("Incompleteness", "Tom", "Tom is no 1", "Content for SM1");
        System.out.println(SM1);
        // Build Tag objects for SM1
        ArrayList<Tag> SM1Tags = new ArrayList<>();
        SM1Tags.add(new Tag(SM1.getID(), "A"));
        SM1Tags.add(new Tag(SM1.getID(), "B"));
        SM1Tags.add(new Tag(SM1.getID(), "C"));
        // Add them to SM1
        SM1.addTags(SM1Tags);

        // 3. Create StudyMaterial #2 (a StudyGuide) with ID = "gg"
        StudyMaterial SM2 = new StudyGuide("gg", "Tom", "tom is coooked", "Content for SM2");
        ArrayList<Tag> SM2Tags = new ArrayList<>();
        SM2Tags.add(new Tag(SM2.getID(), "A"));  // "A" from SM2 should be distinct because SM2.getID() != SM1.getID()
        SM2Tags.add(new Tag(SM2.getID(), "D"));
        SM2.addTags(SM2Tags);

        // 4. Add both materials to the user
        user1.addStudyMaterial(SM1);
        user1.addStudyMaterial(SM2);

        // 5. Use UserStudyMaterialTotalTags to get unique Tag objects
        UserStudyMaterialTotalTags tagFilter = new UserStudyMaterialTotalTags(user1);
        ArrayList<Tag> tagsArray = tagFilter.tagsInDB();

        // 6. Define the expected Tag objects using the actual IDs
        ArrayList<Tag> fileTags = new ArrayList<>();
        fileTags.add(new Tag(SM1.getID(), "A"));
        fileTags.add(new Tag(SM1.getID(), "B"));
        fileTags.add(new Tag(SM1.getID(), "C"));
        fileTags.add(new Tag(SM2.getID(), "A")); // Distinct because SM2.getID() != SM1.getID()
        fileTags.add(new Tag(SM2.getID(), "D"));

        // 7. Compare
        assertEquals(fileTags.size(), tagsArray.size());
        assertTrue(tagsArray.containsAll(fileTags));

        System.out.println("FolderTest completed successfully!");
    }
}
