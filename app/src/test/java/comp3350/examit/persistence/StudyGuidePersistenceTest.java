package comp3350.examit.persistence;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import comp3350.examit.objects.StudyGuide;
import comp3350.examit.persistence.stubs.StudyGuidePersistenceStub;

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
        final StudyGuide newGuide = new StudyGuide("New Guide", "owner", "Content");
        persistence.insertStudyGuide(newGuide);
        assertEquals(3, persistence.getAllStudyGuides().size());
    }

    @Test
    public void testUpdateStudyGuide() {
        StudyGuide oldGuide = persistence.getAllStudyGuides().get(1);
        System.out.println("before update:" + oldGuide.getTitle() + ", " + oldGuide.getContent());
        final StudyGuide updatedGuide = new StudyGuide("Updated Guide", "owner", "# Updated Content");
        persistence.updateStudyGuide(oldGuide, updatedGuide);
        System.out.println("after update: " + persistence.getAllStudyGuides().get(1).getTitle() + ", " + persistence.getAllStudyGuides().get(1).getContent());
        assertEquals(updatedGuide, persistence.getAllStudyGuides().get(1));
    }
} 