package comp3350.srsys.tests;

import junit.framework.Test;
import junit.framework.TestSuite;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.srsys.tests.business.*;
import comp3350.srsys.tests.objects.*;
import comp3350.srsys.tests.business.*;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        StudyMaterialTest.class,
        UserTest.class,
        StudyGuideTest.class,
        FlashCardTest.class,
        UserLoginTest.class,
        UserSignUpTest.class,
        FlashCardSetTest.class
})
public class AllTests
{

}
