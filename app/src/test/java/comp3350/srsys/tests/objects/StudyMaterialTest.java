package comp3350.srsys.tests.objects;

import org.junit.Test;

import comp3350.srsys.objects.StudyMaterial;

import static org.junit.Assert.*;

import java.util.ArrayList;

public class StudyMaterialTest {

    @Test
    public void testNormal(){

        System.out.println("\nTesting StudyMaterial class");
        StudyMaterial testCase = new StudyMaterial("Test 1", "Kunhao", 1);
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


        System.out.println("Finished testing StudyMaterial interface");
    }
}
