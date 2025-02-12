package comp3350.srsys.tests.business;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import comp3350.srsys.business.FavourtingfolderFeature;
import comp3350.srsys.objects.StudyMaterial;
import comp3350.srsys.persistence.stubs.StudyMaterialStub;
import comp3350.srsys.objects.favourtingFolder;
import comp3350.srsys.persistence.stubs.StudyMaterialStub;
public class favourtingfolderFeatureTest {
    @Test
    public void favourtingfolderFeatureTest1() {
        //dB
        comp3350.srsys.persistence.StudyMaterialPersistence DataBase = new StudyMaterialStub();
        List<StudyMaterial> DBdata = DataBase.getList();
        //emptyfolder
        favourtingFolder folders1 = new favourtingFolder();
        folders1.createfolder("Second_favourited");
        folders1.FavourtingStudyMaterial("favourited" , DBdata.get(0).getID());
        folders1.FavourtingStudyMaterial("Second_favourited" , DBdata.get(0).getID());
        folders1.FavourtingStudyMaterial("favourited" , DBdata.get(1).getID());
        folders1.FavourtingStudyMaterial("favourited" , DBdata.get(2).getID());
        FavourtingfolderFeature folderFeature = new FavourtingfolderFeature(folders1);
        folderFeature.setStudyMaterialDataBase(DBdata);
        //build the folder
        //set DB for folder search
        ArrayList<String> tags = new ArrayList<String>();
        tags.add("Physics");
        tags.add("Modern Physics");
        assertTrue("Quantum".equals(folderFeature.getMaterialsInFolderWithTags("favourited",tags).get(0).getID()));
        assertTrue("Relativity".equals(folderFeature.getMaterialsInFolderWithTags("favourited",tags).get(1).getID()));
        assertTrue("Quantum".equals(folderFeature.getMaterialsInFolderWithType("favourited",1).get(0).getID()));
        assertTrue("Relativity".equals(folderFeature.getMaterialsInFolderWithTypeAndTags("favourited",tags,2).get(0).getID()));

    }
}
