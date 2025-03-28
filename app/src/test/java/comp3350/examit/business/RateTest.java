package comp3350.examit.business;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import static org.junit.Assert.assertEquals;

import comp3350.examit.application.Services;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.persistence.RatingPersistence;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.StudyMaterialPersistence;
import comp3350.examit.persistence.TagPersistence;
import comp3350.examit.persistence.hsqldb.RatingPersistenceHSQLDB;
import comp3350.examit.persistence.stubs.StudyGuidePersistenceStub;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static comp3350.examit.business.RatingHelper.getRatingById;
import static comp3350.examit.business.RatingHelper.getNumOfPeopleRatedById;
import static comp3350.examit.business.RatingHelper.setRatingById;


//idk why it is  reading the same script
public class RateTest {
    private RatingPersistence ratingDB ;
    private StudyMaterialPersistence SMDB ;

    @Before
    public void setUp() {
        ratingDB = mock(RatingPersistence.class);
        SMDB = mock(StudyMaterialPersistence.class);
        RatingHelper.manuallySetDB(ratingDB,SMDB);
    }
    @Test
    public void test1()
    {
        when(ratingDB.getRating("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa")).thenReturn(4.5);
        double checkvalue = 4.5;
        assertEquals(checkvalue, RatingHelper.getRatingById("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"), 0.0001);


    }
    @Test
    public void test2()
    {
        when(ratingDB.getRatingPeople("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa")).thenReturn(3);
        int checkvalue = 3;
        assertEquals(checkvalue, RatingHelper.getNumOfPeopleRatedById("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"));


    }


    }

