package comp3350.examit;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.examit.business.FlashCardManagerTest;
import comp3350.examit.business.MockTestManagerTest;
import comp3350.examit.objects.FlashCardTest;
import comp3350.examit.objects.MocktestTest;
import comp3350.examit.objects.StudyGuideTest;
import comp3350.examit.objects.StudyMaterialTest;
import comp3350.examit.objects.MockQuestionTest;
import comp3350.examit.objects.UserTest;
import comp3350.examit.objects.UserXPTest;
import comp3350.examit.objects.FlashCardSetTest;
import comp3350.examit.business.UserLoginTest;
import comp3350.examit.business.UserSignUpTest;
import comp3350.examit.business.FolderTest;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        FlashCardSetTest.class,
        UserSignUpTest.class,
        UserLoginTest.class,
        FlashCardTest.class,
        StudyGuideTest.class,
        StudyMaterialTest.class,
        UserTest.class,
        UserXPTest.class,
        MocktestTest.class,
        FolderTest.class,
        MockQuestionTest.class,
        FlashCardManagerTest.class,
        MockTestManagerTest.class
})
public class AllUnitTests
{

}


