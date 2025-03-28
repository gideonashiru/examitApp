package comp3350.examit.business;

import org.junit.Before;

import java.io.File;
import java.io.IOException;

import comp3350.examit.objects.Mocktest;
import comp3350.examit.persistence.hsqldb.MocktestPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.PersistenceException;
import comp3350.examit.utils.TestUtils;

import org.junit.After;
import org.junit.Test;
import org.mockito.Mock;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;


import static org.junit.Assert.*;
import static org.mockito.Mockito.spy;

import android.content.Context;

//Integration test
public class AccessMocktests {

    private File tempDB;
    private MocktestPersistenceHSQLDB mocktestDB;
    private  String currentUser;

    @Mock
    private Context context;

    private MockTestManager manager;

    @Before
    public void setUp() throws IOException {

        this.tempDB = TestUtils.copyDB(); // Copy test DB
        this.mocktestDB = new MocktestPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
        currentUser = UUID.randomUUID().toString();

        // Insert the required user for foreign key constraint in study materials
        try (Connection conn = mocktestDB.connection();
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO users VALUES(?, ?, ?, ?, ?, ?)"
             )) {
            stmt.setString(1, currentUser);
            stmt.setString(2, "testUser");
            stmt.setString(3, "test@example.com");
            stmt.setString(4, "passWORD");
            stmt.setInt(5, 1);
            stmt.setInt(6, 0);

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenceException("Error setting up foreign key constraints", e);
        }

        manager = new MockTestManager(context, this.mocktestDB);
    }

    @Test
    public void testMocktests(){

        Mocktest mocktest = new Mocktest("TestName",currentUser);
        mocktestDB.insertMockTest(mocktest);

        //retrieves all mock test belonging to the current user logged in to the system
        List<Mocktest> retrievedTests = mocktestDB.getMocktestList(currentUser);
        assertEquals("Should be one object in retrieved tests",1,retrievedTests.size());
        assertNotNull("List of mocktests belonging to 'currentUser' should not be empty", retrievedTests);
        assertEquals("test name should match","TestName", retrievedTests.get(0).getTestName());
        assertEquals("Current User of system should be the owner of the mocktest",currentUser, retrievedTests.get(0).getOwner());

        System.out.println("Finished test AccessMocktests");
    }

    @After
    public void tearDown() {
        if (tempDB != null && tempDB.exists()) {
            this.tempDB.delete();// Reset DB after test
        }

    }



}

