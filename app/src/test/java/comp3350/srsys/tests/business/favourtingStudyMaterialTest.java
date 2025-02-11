package app.src.test.java.comp3350.srsys.tests.business;
import comp3350.srsys.persistence.stubs.StudyMaterialStub;
import comp3350.srsys.objects.favourtingFolder;
import comp3350.srsys.business.UserSignUp;
public class favourtingStudyMaterialTest {
    private comp3350.srsys.objects.favourtingFolder favourtignfolders;
    private comp3350.srsys.persistence.stubs.StudyMaterialStub persistenceStub; // Our stub implementing the persistence interface
    public void setUp() {
        // Instantiate the stub persistence
        persistenceStub = new comp3350.srsys.persistence.stubs.StudyMaterialStub();
        favourtignfolders = new comp3350.srsys.objects.favourtingFolder();
        favourtignfolders = comp3350.srsys.business.FavourtingfolderFeature.setStudyMaterialDataBase(persistenceStub);
    }
}
