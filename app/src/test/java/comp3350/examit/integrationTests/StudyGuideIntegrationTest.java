package comp3350.examit.integrationTests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import comp3350.examit.application.Main;
import comp3350.examit.application.Services;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.hsqldb.PersistenceException;
import comp3350.examit.persistence.hsqldb.StudyGuidePersistenceHSQLDB;
import comp3350.examit.utils.TestUtils;

public class StudyGuideIntegrationTest {
    private StudyGuidePersistenceHSQLDB mockStudyGuideDB;
    private File tempDB;
    private StudyGuide testGuide;
    private String currentUser;

    @Before
    public void setUp() throws IOException {

        this.tempDB = TestUtils.copyDB();
        mockStudyGuideDB = new StudyGuidePersistenceHSQLDB(this.tempDB.getAbsolutePath().replace(".script", ""));
        currentUser = UUID.randomUUID().toString();

        try (Connection conn = mockStudyGuideDB.connection();
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO users VALUES(?, ?, ?, ?)"
             )) {
            stmt.setString(1, currentUser);
            stmt.setString(2, "test_user");
            stmt.setString(3, "test@example.com");
            stmt.setString(4, "password_hash");

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenceException("Error setting up foreign key constraints", e);
        }

        // Create a test study guide
        testGuide = new StudyGuide("Integration Test Guide", currentUser, "# Test Content\n\nThis is integration test content.");
    }

    @After
    public void tearDown() {
        // Clean up the temporary database
        if (tempDB != null && tempDB.exists()) {
            tempDB.delete();
        }
    }

    @Test
    public void testInsertAndRetrieveStudyGuide() {
        // Insert a new study guide
        StudyGuide inserted = mockStudyGuideDB.insertStudyGuide(testGuide);
        assertNotNull("Inserted study guide should not be null", inserted);
        assertNotNull("Inserted study guide should have an ID", inserted.getID());

        // Retrieve the study guide by ID
        StudyGuide retrieved = mockStudyGuideDB.getStudyGuideById(inserted.getID());
        assertNotNull("Retrieved study guide should not be null", retrieved);
        assertEquals("Retrieved title should match", testGuide.getTitle(), retrieved.getTitle());
        assertEquals("Retrieved content should match", testGuide.getContent(), retrieved.getContent());
        assertEquals("Retrieved owner should match", testGuide.getOwner(), retrieved.getOwner());
    }

    @Test
    public void testGetAllStudyGuides() {
        // Get initial count
        List<StudyGuide> initialGuides = mockStudyGuideDB.getAllStudyGuides();
        int initialCount = initialGuides.size();

        // Insert a new study guide
        mockStudyGuideDB.insertStudyGuide(testGuide);

        // Get updated list
        List<StudyGuide> updatedGuides = mockStudyGuideDB.getAllStudyGuides();
        assertEquals("List should have one more study guide", initialCount + 1, updatedGuides.size());
    }

    @Test
    public void testUpdateStudyGuide() {
        // Insert a study guide
        StudyGuide inserted = mockStudyGuideDB.insertStudyGuide(testGuide);

        // Create an updated version
        StudyGuide updatedGuide = new StudyGuide(
                inserted.getID(),
                inserted.getOwner(),
                "Updated Title",
                "# Updated Content\n\nThis content has been modified."
        );

        // Update the study guide
        StudyGuide result = mockStudyGuideDB.updateStudyGuide(inserted, updatedGuide);
        assertNotNull("Updated study guide should not be null", result);

        // Retrieve it and verify changes
        StudyGuide retrieved = mockStudyGuideDB.getStudyGuideById(inserted.getID());
        assertEquals("Title should be updated", "Updated Title", retrieved.getTitle());
        assertEquals("Content should be updated", "# Updated Content\n\nThis content has been modified.", retrieved.getContent());
    }

    @Test
    public void testDeleteStudyGuide() {
        // Insert a study guide
        StudyGuide inserted = mockStudyGuideDB.insertStudyGuide(testGuide);
        String guideId = inserted.getID();

        // Verify it exists
        assertNotNull(mockStudyGuideDB.getStudyGuideById(guideId));

        // Delete it
        mockStudyGuideDB.deleteStudyGuide(inserted);

        // Verify it no longer exists
        assertNull(mockStudyGuideDB.getStudyGuideById(guideId));
    }

    @Test
    public void testGetStudyGuideByUserId() {
        // Insert a study guide with a specific owner
        String testOwner = "test_integration_owner";
        StudyGuide ownerGuide = new StudyGuide("Owner's Guide", testOwner, "# Owner Content");
        mockStudyGuideDB.insertStudyGuide(ownerGuide);

        // Retrieve study guide by owner
        StudyGuide retrieved = mockStudyGuideDB.getStudyGuideByUserId(testOwner);
        assertNotNull("Should retrieve a study guide for the owner", retrieved);
        assertEquals("Owner should match", testOwner, retrieved.getOwner());
    }
}