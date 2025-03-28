package comp3350.examit;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.examit.integrationTests.AccessFlashcardSets;
import comp3350.examit.integrationTests.AccessMocktests;
import comp3350.examit.integrationTests.AccessTags;
import comp3350.examit.integrationTests.AccessUsers;


@RunWith(Suite.class)
@Suite.SuiteClasses({
        AccessFlashcardSets.class,
        AccessMocktests.class,
        AccessUsers.class,
        AccessTags.class
})
public class AllIntegrationTests {

}

