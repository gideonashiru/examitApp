package comp3350.examit.objects;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import comp3350.examit.objects.StudyGuide;

public class StudyGuideTest {
    private StudyGuide studyGuide;
    private final String testTitle = "COMP 3350 notes";
    private final String testContent = "# My Notes";

    @Before
    public void setUp() {
        studyGuide = new StudyGuide(testTitle, "owner", testContent);
    }

    @Test
    public void testGetTitle() {
        System.out.println("Test Title: " + testTitle);
        System.out.println("Study Guide Title: " + studyGuide.getTitle());
        assertEquals(testTitle, studyGuide.getTitle());
    }

    @Test
    public void testGetContent() {
        assertEquals(testContent, studyGuide.getContent());
    }

    @Test
    public void testConstructor() {
        assertNotNull(studyGuide);
    }
} 