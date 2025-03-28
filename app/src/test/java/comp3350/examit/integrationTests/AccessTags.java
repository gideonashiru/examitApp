package comp3350.examit.integrationTests;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import comp3350.examit.business.UserStudyMaterialTotalTags;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.hsqldb.TagPersistenceHSQLDB;
import comp3350.examit.utils.TestUtils;
import comp3350.examit.objects.User;

public class AccessTags {
    private File tempDB;
    private TagPersistenceHSQLDB tagDB;

    @Before
    public void setUp() throws IOException {
        // Copy test DB so tests run against a fresh instance
        this.tempDB = TestUtils.copyDB();
        // Instantiate the persistence using the temporary DB path.
        this.tagDB = new TagPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
    }

    @Test
    public void testInsertAndRetrieveTag() {
        // Use a sample materialId (must exist in your test DB's studyMaterial table)
        String materialId = "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa";
        Tag tag = new Tag(materialId, "English");

        // Insert the tag and assert success
        boolean inserted = tagDB.insertTag(tag);
        assertTrue("Tag should be inserted successfully", inserted);

        // Retrieve all tags associated with the material
        List<Tag> tags = tagDB.getTagsByMaterialId(materialId);
        assertNotNull("Tags list should not be null", tags);
        assertFalse("Tags list should not be empty", tags.isEmpty());

        // Check that our inserted tag appears (by content) in the list.
        boolean found = false;
        for (Tag t : tags) {
            if ("English".equalsIgnoreCase(t.getTag())) {
                found = true;
                break;
            }
        }
        assertTrue("Inserted tag should be found in the list", found);
    }

    @Test
    public void testUpdateTag() {
        String materialId = "bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb"; // sample material ID
        Tag tag = new Tag(materialId, "initial");
        // Insert the tag first.
        boolean inserted = tagDB.insertTag(tag);
        assertTrue("Tag should be inserted successfully", inserted);

        // Retrieve current tags for the material
        List<Tag> tagsBefore = tagDB.getTagsByMaterialId(materialId);
        assertFalse("Tags list should not be empty", tagsBefore.isEmpty());

        Tag insertedTag = null;
        for (Tag t : tagsBefore) {
            if ("initial".equalsIgnoreCase(t.getTag())) {
                insertedTag = t;
                break;
            }
        }
        assertNotNull("Inserted tag should be found", insertedTag);

        // Update the tag's text
        insertedTag.setTag("updated");
        boolean updated = tagDB.updateTag(insertedTag);
        assertTrue("Tag should be updated successfully", updated);

        // Retrieve the updated tag by its id
        Tag updatedTag = tagDB.getTagById(insertedTag.getTagId());
        assertNotNull("Updated tag should be retrievable", updatedTag);
        assertEquals("Tag text should be updated", "updated", updatedTag.getTag());
    }

    @Test
    public void testDeleteTag() {
        String materialId = "cccccccc-cccc-cccc-cccc-cccccccccccc"; // sample material ID
        Tag tag = new Tag(materialId, "deleteMe");
        boolean inserted = tagDB.insertTag(tag);
        assertTrue("Tag should be inserted successfully", inserted);

        // Retrieve tags to verify insertion
        List<Tag> tagsBefore = tagDB.getTagsByMaterialId(materialId);
        Tag insertedTag = null;
        for (Tag t : tagsBefore) {
            if ("deleteMe".equalsIgnoreCase(t.getTag())) {
                insertedTag = t;
                break;
            }
        }
        assertNotNull("Inserted tag should be found", insertedTag);

        // Delete the tag
        boolean deleted = tagDB.deleteTag(insertedTag.getTagId());
        assertTrue("Tag should be deleted successfully", deleted);

        // Verify deletion by attempting to retrieve the tag
        Tag deletedTag = tagDB.getTagById(insertedTag.getTagId());
        assertNull("Deleted tag should not be retrievable", deletedTag);
    }

    @Test
    public void testRegisterTagAcrossSeams() {
        // Suppose you have a business layer method that registers a tag for a given study material,
        // and then you want to retrieve it. This test covers the seam between the business and persistence layers.
        // For demonstration, we use the persistence layer directly.

        String materialId = "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa";
        Tag tag = new Tag(materialId, "History");
        // Use business logic (or directly call the persistence) to add the tag.
        boolean inserted = tagDB.insertTag(tag);
        assertTrue("Tag should be inserted successfully", inserted);

        // Now, retrieve tags for the material.
        List<Tag> tags = tagDB.getTagsByMaterialId(materialId);
        assertNotNull("Tags list should not be null", tags);
        boolean found = false;
        for (Tag t : tags) {
            if ("History".equalsIgnoreCase(t.getTag())) {
                found = true;
                break;
            }
        }
        assertTrue("The 'History' tag should be found in the list", found);
    }

    @Test
    public void testTagsInDBReturnsUniqueTags() {
        // Create a user.
        User user = new User("TestUser", "test@example.com", "hashedpassword");

        // Create StudyMaterial #1 and add some tags.
        StudyMaterial sm1 = new StudyMaterial("SM1", user.getUserId(), "Material 1", 1);
        sm1.addTag(new Tag(sm1.getID(), "History"));
        sm1.addTag(new Tag(sm1.getID(), "Science"));

        // Create StudyMaterial #2 and add tags, including a duplicate.
        StudyMaterial sm2 = new StudyMaterial("SM2", user.getUserId(), "Material 2", 1);
        sm2.addTag(new Tag(sm2.getID(), "History")); // duplicate across study materials
        sm2.addTag(new Tag(sm2.getID(), "Math"));

        // Add study materials to the user.
        user.addStudyMaterial(sm1);
        user.addStudyMaterial(sm2);

        // Create instance of UserStudyMaterialTotalTags.
        UserStudyMaterialTotalTags tagFilter = new UserStudyMaterialTotalTags(user);

        // Call the method.
        ArrayList<Tag> uniqueTags = tagFilter.tagsInDB();

        // Verify expected outcome:
        // In this case, you expect: "History", "Science", "Math".
        assertEquals("There should be 3 unique tags", 3, uniqueTags.size());
        // You can further assert that the list contains each tag.
        // (This requires that Tag.equals() is properly overridden for content-based equality.)
        assertTrue(uniqueTags.contains(new Tag("SM1", "History")) || uniqueTags.contains(new Tag("SM2", "History")));
        assertTrue(uniqueTags.contains(new Tag("SM1", "Science")));
        assertTrue(uniqueTags.contains(new Tag("SM2", "Math")));
    }


    @After
    public void tearDown() {
        // Clean up the temporary database file after tests finish.
        if (tempDB != null) {
            tempDB.delete();
        }
    }
}
