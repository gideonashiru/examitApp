package comp3350.examit.business;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

import comp3350.examit.application.Services;
import comp3350.examit.persistence.RatingPersistence;
import comp3350.examit.persistence.TagPersistence;

//idk why it is  reading the same script
public class RateTest {
    private RatingPersistence persistence;
    private TagPersistence persistence2;

    @Before
    public void setUp() {
        persistence = Services.getRatingPersistence();
    }
    @Test
    public void checkrating (){
        assertEquals(4.5, persistence.getRating("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa"), 0.001);
        assertEquals(3.22, persistence.getRating("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb"), 0.001);
    }
}
