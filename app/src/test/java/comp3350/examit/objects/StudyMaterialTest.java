package comp3350.examit.objects;

import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class StudyMaterialTest {

    @Test
    public void testNormal() {
        System.out.println("\nTesting StudyMaterial class");

        // Create a StudyMaterial with ID = "Test 1"
        StudyMaterial testCase = new StudyMaterial("Test 1", "Kunhao", "Test 1", 1);
        assertEquals("Test 1", testCase.getID());
        assertEquals("Kunhao", testCase.getOwner());
        assertEquals(1, testCase.getType());
        assertEquals("Test 1", testCase.getTitle());

        // Create a list of Tag objects instead of strings
        ArrayList<Tag> testTags = new ArrayList<>();
        ArrayList<Tag> emptyTags = new ArrayList<>();

        // Populate testTags with Tag objects that have materialId = "Test 1"
        testTags.add(new Tag("Test 1", "1"));
        testTags.add(new Tag("Test 1", "2"));
        testTags.add(new Tag("Test 1", "3"));
        testTags.add(new Tag("Test 1", "4"));
        testTags.add(new Tag("Test 1", "5"));

        // addTags should add all 5 tags
        assertEquals(5, testCase.addTags(testTags));
        assertTrue(testCase.checkTags(testTags));

        // Attempt to add the same tags again; none should be added
        assertEquals(0, testCase.addTags(testTags));

        // Remove the Tag with text = "5" from testTags
        Tag tag5 = new Tag("Test 1", "5");
        testTags.remove(tag5);

        // We should still find the other four tags in the StudyMaterial
        assertTrue(testCase.checkTags(testTags));

        // Remove tags "4", "3", "2" from testTags
        Tag tag4 = new Tag("Test 1", "4");
        Tag tag3 = new Tag("Test 1", "3");
        Tag tag2 = new Tag("Test 1", "2");
        testTags.remove(tag4);
        testTags.remove(tag3);
        testTags.remove(tag2);

        // Now testTags only has the tag "1"
        assertTrue(testCase.checkTags(testTags));

        // Adding emptyTags should add 0
        assertEquals(0, testCase.addTags(emptyTags));

        // removeTags should remove 1 from the StudyMaterial
        assertEquals(1, testCase.removeTags(testTags));
        // Trying to remove again should remove 0
        assertEquals(0, testCase.removeTags(testTags));

        // modifyTags with testTags (which has 1 item)
        assertEquals(1, testCase.modifyTags(testTags));
        // The StudyMaterial's list should contain the single Tag("Test 1", "1")
        assertTrue(testCase.getTags().contains(new Tag("Test 1", "1")));
        assertEquals(1, testCase.getTags().size());

        // Add a single tag: "test"
        testCase.addTag(new Tag("Test 1", "test"));
        assertEquals(2, testCase.getTags().size());

        System.out.println("Finished testing StudyMaterial interface");
    }
}
