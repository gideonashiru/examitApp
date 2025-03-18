package comp3350.examit.business;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;
import java.util.List;

import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.hsqldb.TagPersistenceHSQLDB;
import comp3350.examit.utils.TestUtils;

public class AccessTags {

    private File tempDB;
    private TagPersistenceHSQLDB tagDB;

    @Before
    public void setUp() throws IOException {
        // Copy the test DB to a temporary file so tests run against a fresh DB instance
        this.tempDB = TestUtils.copyDB();
        // Create the TagPersistenceHSQLDB object with the path to the temporary DB
        this.tagDB = new TagPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
    }

    @Test
    public void testInsertAndRetrieveTag() {
        // Use a materialId that exists in the test script
        String materialId = "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa";
        Tag tag = new Tag(materialId, "English");

        // Insert the tag
        boolean inserted = tagDB.insertTag(tag);
        assertTrue("Tag should be inserted successfully", inserted);

        // Retrieve and print all tags for the materialId
        List<Tag> tags = tagDB.getTagsByMaterialId(materialId);
        System.out.println("Tags for material " + materialId + ": " + tags);
        assertNotNull("Tags list should not be null", tags);
        assertFalse("Tags list should not be empty", tags.isEmpty());

        // Verify that at least one tag matches "biology"
        boolean found = false;
        for (Tag t : tags) {
            if ("biology".equals(t.getTag())) {
                found = true;
                break;
            }
        }
        assertTrue("Inserted tag should be found in the list", found);
    }

    @Test
    public void testUpdateTag() {
        // Use an existing materialId from test script (for example, the study guide)
        String materialId = "bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb";
        Tag tag = new Tag(materialId, "initial");
        boolean inserted = tagDB.insertTag(tag);
        assertTrue("Tag should be inserted successfully", inserted);

        // Retrieve and print current tags for materialId
        List<Tag> tagsBefore = tagDB.getTagsByMaterialId(materialId);
        System.out.println("Before update, tags for material " + materialId + ": " + tagsBefore);
        assertFalse("Tags list should not be empty", tagsBefore.isEmpty());

        Tag insertedTag = null;
        for (Tag t : tagsBefore) {
            if ("initial".equals(t.getTag())) {
                insertedTag = t;
                break;
            }
        }
        assertNotNull("Inserted tag should be found", insertedTag);

        // Update the tag's value
        insertedTag.setTag("updated");
        boolean updated = tagDB.updateTag(insertedTag);
        assertTrue("Tag should be updated successfully", updated);

        // Retrieve and print updated tag
        Tag updatedTag = tagDB.getTagById(insertedTag.getTagId());
        System.out.println("After update, tag with id " + insertedTag.getTagId() + ": " + updatedTag);
        assertNotNull("Updated tag should be retrievable", updatedTag);
        assertEquals("Tag text should be updated", "updated", updatedTag.getTag());
    }

    @Test
    public void testDeleteTag() {
        // Use an existing materialId from the test script (for example, the mock test)
        String materialId = "cccccccc-cccc-cccc-cccc-cccccccccccc";
        Tag tag = new Tag(materialId, "deleteMe");
        boolean inserted = tagDB.insertTag(tag);
        assertTrue("Tag should be inserted successfully", inserted);

        // Retrieve and print current tags for materialId
        List<Tag> tagsBefore = tagDB.getTagsByMaterialId(materialId);
        System.out.println("Before deletion, tags for material " + materialId + ": " + tagsBefore);
        Tag insertedTag = null;
        for (Tag t : tagsBefore) {
            if ("deleteMe".equals(t.getTag())) {
                insertedTag = t;
                break;
            }
        }
        assertNotNull("Inserted tag should be found", insertedTag);

        // Delete the tag
        boolean deleted = tagDB.deleteTag(insertedTag.getTagId());
        assertTrue("Tag should be deleted successfully", deleted);

        // Try to retrieve the deleted tag and print result
        Tag deletedTag = tagDB.getTagById(insertedTag.getTagId());
        System.out.println("After deletion, tag with id " + insertedTag.getTagId() + ": " + deletedTag);
        assertNull("Deleted tag should not be retrievable", deletedTag);
    }

    @After
    public void tearDown() {
        // Delete the temporary DB file after the test finishes to clean up
        this.tempDB.delete();
    }
}
