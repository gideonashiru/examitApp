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
        List<StudyMaterial> DBdata  = DataBase.getList();


        favourtingFolder folders1 = new favourtingFolder();
        assertTrue("favourited".equals(folders1.returnfolderName(0)));
        folders1.createfolder("Second_favourited");
        assertTrue("Second_favourited".equals(folders1.returnfolderName(1)));
        folders1.createfolder("Third_favourited");
        assertTrue("Third_favourited".equals(folders1.returnfolderName(2)));
        folders1.FavourtingStudyMaterial("favourited" , DBdata.get(0).getID());
        assertTrue("Quantum".equals(folders1.returnfolderStudyMaterialSID("favourited",0)));
        folders1.FavourtingStudyMaterial("favourited" , DBdata.get(1).getID());
        assertTrue("Relativity".equals(folders1.returnfolderStudyMaterialSID("favourited",1)));
        folders1.FavourtingStudyMaterial("Second_favourited" , DBdata.get(0).getID());
        assertTrue("Quantum".equals(folders1.returnfolderStudyMaterialSID("Second_favourited",0)));

        folders1.UnfavourtingStudyMaterial("favourited" , DBdata.get(0).getID());
        assertTrue("Relativity".equals(folders1.returnfolderStudyMaterialSID("favourited",0)));
        assert !folders1.returnfolderStudyMaterials("favourited").isEmpty();

        folders1.removefolder("Third_favourited");
        assert folders1.returnfolderStudyMaterials("Third_favourited") ==null;
        //UnfavourtingStudyMaterial(String filename , String materialSID)


    }






}
