package comp3350.examit;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.examit.business.AccessTags;
import comp3350.examit.business.AccessUsers;


@RunWith(Suite.class)
@Suite.SuiteClasses({
        AccessUsers.class,
        AccessTags.class
})
public class AllIntegrationTests {

}

