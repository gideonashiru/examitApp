package comp3350.examit;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.examit.business.AccessFlashcardSets;
import comp3350.examit.business.AccessFolderTest;
import comp3350.examit.business.AccessMocktests;
import comp3350.examit.business.AccessRateTest;
import comp3350.examit.business.AccessTags;
import comp3350.examit.business.AccessUsers;
import comp3350.examit.business.AccessStudyGuides;


@RunWith(Suite.class)
@Suite.SuiteClasses({
        AccessFlashcardSets.class,
        AccessMocktests.class,
        AccessUsers.class,
        AccessTags.class,
        AccessStudyGuides.class,
        AccessFolderTest.class,
        AccessRateTest.class,

})
public class AllIntegrationTests {

}

