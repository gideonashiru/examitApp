package comp3350.srsys.tests.objects;
import comp3350.srsys.objects.StudyMaterial;
import comp3350.srsys.objects.favourtingFolder;
import static org.junit.Assert.*;
import comp3350.srsys.persistence.StudyMaterialPersistence;
import comp3350.srsys.persistence.stubs.StudyMaterialStub;

import org.junit.Test;

import java.util.List;

public class FavourtingFolderTest {
    @Test
            public void FavourtingFolderTest1(){
        System.out.print("FavourtingFolderTest start");
        comp3350.srsys.persistence.StudyMaterialPersistence DataBase = new StudyMaterialStub();
        // initial database
        List<StudyMaterial> DBdata  = DataBase.getList();

        // folder create
        favourtingFolder folders1 = new favourtingFolder();
        // should have a folder call favourited as default
        assertTrue("favourited".equals(folders1.returnfolderName(0)));
        // should cread a second folder
        folders1.createfolder("Second_favourited");
        assertTrue("Second_favourited".equals(folders1.returnfolderName(1)));
        // should create third folder
        folders1.createfolder("Third_favourited");
        assertTrue("Third_favourited".equals(folders1.returnfolderName(2)));

        // should add the data into folder one "favourited"
        folders1.FavourtingStudyMaterial("favourited" , DBdata.get(0).getID());
        assertTrue("Quantum".equals(folders1.returnfolderStudyMaterialSID("favourited",0)));
        //should add second data into folder one "favourited"
        folders1.FavourtingStudyMaterial("favourited" , DBdata.get(1).getID());
        assertTrue("Relativity".equals(folders1.returnfolderStudyMaterialSID("favourited",1)));
        // should add fist data to folder two "Second_favourited"
        folders1.FavourtingStudyMaterial("Second_favourited" , DBdata.get(0).getID());
        assertTrue("Quantum".equals(folders1.returnfolderStudyMaterialSID("Second_favourited",0)));
        // should remove the data into folder one "favourited" and push up the remain data to the front
        folders1.UnfavourtingStudyMaterial("favourited" , DBdata.get(0).getID());
        assertTrue("Relativity".equals(folders1.returnfolderStudyMaterialSID("favourited",0)));
        //folder one "favourited" should not be empty
        assert !folders1.returnfolderStudyMaterials("favourited").isEmpty();
        //folder three "Third_favourited" should be gone in the system
        folders1.removefolder("Third_favourited");
        assert folders1.returnfolderStudyMaterials("Third_favourited") ==null;


    }






}
