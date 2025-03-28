package comp3350.examit.business;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

import comp3350.examit.persistence.RatingPersistence;
import comp3350.examit.persistence.StudyMaterialPersistence;
import comp3350.examit.persistence.hsqldb.MocktestPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.RatingPersistenceHSQLDB;
import comp3350.examit.utilities.RatingHelper;
import comp3350.examit.utils.TestUtils;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;


//idk why it is  reading the same script
public class AccessRateTest {
    private RatingPersistence ratingDB ;
    private StudyMaterialPersistence SMDB ;
    private File tempDB;

    @Before
    public void setUp() throws IOException {
        this.tempDB = TestUtils.copyDB(); // Copy test DB
        ratingDB = new RatingPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));;
        SMDB = mock(StudyMaterialPersistence.class);
        RatingHelper.manuallySetDB(ratingDB,SMDB);
    }
    @Test
    public void test1()
    {
        double checkvalue = 4.5;
        assertEquals(checkvalue, RatingHelper.getRatingById("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"), 0.0001);


    }
    @Test
    public void test2()
    {
        int checkvalue = 3;
        assertEquals(checkvalue, RatingHelper.getNumOfPeopleRatedById("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"));


    }
    @Test
    public void test3()
    {
        RatingHelper.setRatingById("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa",5);
        double newRate  =  4.625;
        int ratedPeople = 4;
        assertEquals(newRate, RatingHelper.getRatingById("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"), 0.0001);
        assertEquals(ratedPeople, RatingHelper.getNumOfPeopleRatedById("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"));


    }
    @After
    public void tearDown() {
        this.tempDB.delete(); // Reset DB after test
    }


    }

