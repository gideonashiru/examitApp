package comp3350.examit.integrationTests;

import comp3350.examit.business.FlashCardManager;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.persistence.hsqldb.FlashCardPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.PersistenceException;
import comp3350.examit.utils.TestUtils;


import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import org.mockito.Mock;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.spy;

import android.content.Context;

public class AccessFlashcardSets {
    private File tempDB;
    private FlashCardPersistenceHSQLDB flashcardDB;
    private  String currentUser;
    FlashCardManager manager;
    @Mock
    private Context context;

    @Before
    public void setUp() throws IOException {
        this.tempDB = TestUtils.copyDB(); // Copy test DB
        this.flashcardDB = new FlashCardPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));

        currentUser = UUID.randomUUID().toString();

        // Insert the required user for foreign key constraint in study materials
        try (Connection conn = flashcardDB.connection();
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO users VALUES(?, ?, ?, ?, ?)"
             )) {
            stmt.setString(1, currentUser);
            stmt.setString(2, "testUser");
            stmt.setString(3, "test@example.com");
            stmt.setString(4, "passWORD");
            stmt.setString(5, "Student");

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenceException("Error setting up foreign key constraints", e);
        }

        manager = new FlashCardManager(context, this.flashcardDB);

    }
    //@Test
    public void testFlashCards(){

       // FlashCardSet cardSet = new FlashCardSet("testSetName", currentUser);
        List <FlashCardSet> sets = new ArrayList<>();

        boolean addSet = manager.isSetNameValid("testSetName",currentUser);
        assertTrue("Should be able to add test with above name", addSet);

        FlashCardManager tempManager = spy(manager);
        doNothing().when(tempManager).showToast(anyString()); // Ignore the Toast call

        // Card set is inserted into injected DB here, by manager
        tempManager.createFlashcardSet(sets,"testSetName","", currentUser );
        //uses flashcardDB.insertCardSet(cardSet); in above call

         addSet = manager.isSetNameValid("testSetName",currentUser);
        assertFalse("Should not be able to add test with same name again",addSet);

        boolean addCard = tempManager.saveFlashcard("Q1","A1", 0, sets);
        assertTrue("Card should be added to sets" , addCard);

        List <FlashCardSet> retrievedSets = manager.getFlashCardSets(currentUser);
        assertEquals("Should be one object in retrieved sets: testSet",1,retrievedSets.size());
        assertNotNull("List of mocktests belonging to 'currentUser' should not be empty", retrievedSets);
        assertEquals("Set name should match","testSetName", retrievedSets.get(0).getDeckName());
        assertEquals("Current User of system should be the owner of the card set",currentUser, retrievedSets.get(0).getOwner());

        System.out.println("Finished test AccessFlashcardSets");
    }

    @After
    public void tearDown() {
        this.tempDB.delete(); // Reset DB after test
    }

}
