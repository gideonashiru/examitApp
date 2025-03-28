package comp3350.examit.objects;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.content.Context;
import android.widget.TextView;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;

import io.noties.markwon.Markwon;

public class StudyGuideUnitTest {
    private StudyGuide studyGuide;
    private final String testTitle = "Test Title";
    private final String testOwner = "test_owner";
    private final String testContent = "# Test Content\n\nThis is a test.";
    
    @Mock
    private Context mockContext;
    
    @Mock
    private TextView mockTextView;
    
    @Mock
    private Markwon mockMarkwon;
    
    @Before
    public void setUp() {
        studyGuide = new StudyGuide(testTitle, testOwner, testContent);
    }
    
    @Test
    public void testStudyGuideCreation() {
        assertNotNull(studyGuide);
        assertEquals(testTitle, studyGuide.getTitle());
        assertEquals(testOwner, studyGuide.getOwner());
        assertEquals(testContent, studyGuide.getContent());
        assertEquals(2, studyGuide.getType()); // Type 2 for study guide
    }
    
    @Test
    public void testStudyGuideSetContent() {
        String newContent = "# Updated Content\n\nThis content has been updated.";
        studyGuide.setContent(newContent);
        assertEquals(newContent, studyGuide.getContent());
    }
    
    @Test
    public void testStudyGuideWithId() {
        String testId = "test-id-123";
        StudyGuide guideWithId = new StudyGuide(testId, testOwner, testTitle, testContent);
        
        assertNotNull(guideWithId);
        assertEquals(testId, guideWithId.getID());
        assertEquals(testTitle, guideWithId.getTitle());
        assertEquals(testOwner, guideWithId.getOwner());
        assertEquals(testContent, guideWithId.getContent());
    }
} 