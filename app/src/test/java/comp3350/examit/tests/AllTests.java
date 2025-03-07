package comp3350.examit.tests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.examit.persistence.StudyGuidePersistenceTest;
import comp3350.examit.tests.business.FlashCardSetTest;
import comp3350.examit.tests.business.UserLoginTest;
import comp3350.examit.tests.business.UserSignUpTest;
import comp3350.examit.tests.objects.*;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        StudyGuidePersistenceTest.class,
        FlashCardSetTest.class,
        UserSignUpTest.class,
        UserLoginTest.class,
        FlashCardTest.class,
        StudyGuidePersistenceTest.class,
        StudyGuideTest.class,
        StudyMaterialTest.class,
        UserTest.class,
        MocktestTest.class,
        TestQuestionTest.class
})
public class AllTests
{

}
