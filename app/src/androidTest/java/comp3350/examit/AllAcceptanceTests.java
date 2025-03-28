package comp3350.examit;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.examit.systemTests.AccountManagementSystemTest;
import comp3350.examit.systemTests.AllStudyMaterialsAcceptanceTest;
import comp3350.examit.systemTests.FlashCardAcceptanceTest;
import comp3350.examit.systemTests.FoldersAcceptanceTest;
import comp3350.examit.systemTests.MocktestAcceptanceTest;
import comp3350.examit.systemTests.RatingAcceptanceTest;
import comp3350.examit.systemTests.StudyGuideAcceptanceTest;
import comp3350.examit.systemTests.XPSystemTest;


@RunWith(Suite.class)
@Suite.SuiteClasses({
        AllStudyMaterialsAcceptanceTest.class,
        FlashCardAcceptanceTest.class,
        MocktestAcceptanceTest.class,
        StudyGuideAcceptanceTest.class,
        AccountManagementSystemTest.class,
        XPSystemTest.class,
        FoldersAcceptanceTest.class,
        RatingAcceptanceTest.class
})
public class AllAcceptanceTests {

}

