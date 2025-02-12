package comp3350.examit.tests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import comp3350.examit.tests.objects.*;
import comp3350.examit.tests.business.CalculateGPATest;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        StudentTest.class,
        CourseTest.class,
        SCTest.class,
        CalculateGPATest.class,
        StudyMaterialTest.class
})
public class AllTests
{

}
