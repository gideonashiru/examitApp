package comp3350.srsys.persistence;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;
;
import comp3350.srsys.objects.StudyGuide;
import comp3350.srsys.persistence.stubs.StudyGuidePersistenceStub;

public class StudyGuidePersistenceTest {
    private StudyGuidePersistence persistence;

    @Before
    public void setUp() {
        persistence = new StudyGuidePersistenceStub();
    }

    @Test
    public void testGetAllStudyGuides() {
        assertEquals(2, persistence.getAllStudyGuides().size());
    }

    @Test
    public void testInsertStudyGuide() {
        final StudyGuide newGuide = new StudyGuide("New Guide", "Content");
        persistence.insertStudyGuide(newGuide);
        assertEquals(3, persistence.getAllStudyGuides().size());
    }

    @Test
    public void testUpdateStudyGuide() {

    }
} 