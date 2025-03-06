package comp3350.examit.tests.objects;

import org.junit.Test;

import comp3350.examit.objects.StudyMaterial;

import java.util.ArrayList;

public class StudyMaterialTest {

    @Test
    public void testNormal(){

        System.out.println("\nTesting StudyMaterial class");
        StudyMaterial testCase = new StudyMaterial("Test 1", "Kunhao","Test 1", 1);
        assert testCase.getID().equals("Test 1");
        assert testCase.getOwner().equals("Kunhao");
        assert testCase.getType() == 1;
        assert testCase.getTitle().equals("Test 1");
        ArrayList<String> testTags = new ArrayList<>();
        ArrayList<String> emptyTags = new ArrayList<>();
        testTags.add("1");
        testTags.add("2");
        testTags.add("3");
        testTags.add("4");
        testTags.add("5");
        assert testCase.addTags(testTags) == 5;
        assert testCase.checkTags(testTags);
        assert testCase.addTags(testTags) == 0;
        testTags.remove("5");
        assert testCase.checkTags(testTags);
        testTags.remove("4");
        testTags.remove("3");
        testTags.remove("2");
        assert testCase.checkTags(testTags);
        assert testCase.addTags(emptyTags) == 0;
        assert testCase.removeTags(testTags) == 1;
        assert testCase.removeTags(testTags) == 0;
        assert testCase.modifyTags(testTags) == 1;
        assert testCase.getTags().contains("1");
        assert testCase.getTags().size() == 1;
        testCase.addTag("test");
        assert testCase.getTags().size() == 2;


        System.out.println("Finished testing StudyMaterial interface");
    }
}
