package comp3350.examit;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.examit.business.AccessFlashcardSets;
import comp3350.examit.business.AccessMocktests;
import comp3350.examit.business.AccessTags;
import comp3350.examit.business.AccessUsers;
import comp3350.examit.business.AccessStudyGuides;
import comp3350.examit.business.FlashCardManagerTest;
import comp3350.examit.business.AccessFolderTest;
import comp3350.examit.business.MockTestManagerTest;
import comp3350.examit.business.UserLoginTest;
import comp3350.examit.business.UserSignUpTest;
import comp3350.examit.business.AccessRateTest;
import comp3350.examit.objects.FlashCardSetTest;
import comp3350.examit.objects.FlashCardTest;
import comp3350.examit.objects.MockQuestionTest;
import comp3350.examit.objects.MocktestTest;
import comp3350.examit.objects.StudyGuideTest;
import comp3350.examit.objects.StudyMaterialTest;
import comp3350.examit.objects.UserTest;
import comp3350.examit.objects.UserXPTest;



@RunWith(Suite.class)
@Suite.SuiteClasses({
        //unit tests
        FlashCardSetTest.class,
        UserSignUpTest.class,
        UserLoginTest.class,
        FlashCardTest.class,
        StudyGuideTest.class,
        StudyMaterialTest.class,
        UserTest.class,
        UserXPTest.class,
        MocktestTest.class,
        MockQuestionTest.class,
        FlashCardManagerTest.class,
        MockTestManagerTest.class,
        //integration tests
        AccessFlashcardSets.class,
        AccessMocktests.class,
        AccessUsers.class,
        AccessTags.class,
        AccessStudyGuides.class,
        AccessFolderTest.class,
        AccessRateTest.class,
        //system tests


})
public class AllTests {
}
