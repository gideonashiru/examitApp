package comp3350.examit.business;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import static org.junit.Assert.assertEquals;

import comp3350.examit.application.Services;
import comp3350.examit.persistence.RatingPersistence;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.TagPersistence;
import comp3350.examit.persistence.hsqldb.RatingPersistenceHSQLDB;
import comp3350.examit.persistence.stubs.StudyGuidePersistenceStub;

public class rateTest {
    private RatingPersistence persistence;
    private TagPersistence persistence2;

    @Before
    public void setUp() {
        persistence = Services.getRatingPersistence();
        persistence2 = Services.getTagPersistence();
    }
    @Test
    public void checkrating (){
        assertEquals(4.5, persistence.getRating("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"), 0.001);
        assertEquals(3.22, persistence.getRating("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb"), 0.001);
    }
}
