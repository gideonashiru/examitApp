package comp3350.srsys.tests.business;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import comp3350.srsys.business.StudyMaterialFilter;
import comp3350.srsys.objects.StudyMaterial;
import comp3350.srsys.persistence.stubs.StudyMaterialStub;
import comp3350.srsys.objects.favourtingFolder;
import comp3350.srsys.persistence.stubs.StudyMaterialStub;

public class StudyMaterialFilterTest {
    @Test
    public void StudyMaterialFilterTest1() {
        comp3350.srsys.persistence.StudyMaterialPersistence DataBase = new StudyMaterialStub();
        List<StudyMaterial> DBdata = DataBase.getList();
        StudyMaterialFilter dataWithFeature = new StudyMaterialFilter(DBdata);
        dataWithFeature.setStudyMaterialDB(DBdata);
        //search by tags
        List<String> tags = new ArrayList<String>();
        tags.add("Physics");
        tags.add("Modern Physics");
        tags.add("Quantum Theory");
        tags.add("Photon");
        assertTrue("Quantum".equals(dataWithFeature.FilterByTag(tags).get(0).getID()));
        //search by tags
        List<String> tags2 = new ArrayList<String>();
        tags2.add("Physics");
        tags2.add("Modern Physics");
        tags2.add("Special Relativity");
        tags2.add("General Relativity");
        assertTrue("Relativity".equals(dataWithFeature.FilterByTag(tags2).get(0).getID()));
        //search by type
        assertTrue("Quantum".equals(dataWithFeature.FilterByType(1).get(0).getID()));
        assertTrue("Incompleteness".equals(dataWithFeature.FilterByType(1).get(1).getID()));
        //search by tags and type , will return Study Material that have tags equal or more that the taget tags set
        List<String> tags3 = new ArrayList<String>();
        tags3.add("Math");
        tags3.add("Modern Mathematics");
        assertTrue("Set Theory".equals(dataWithFeature.filterByTypeAndTag(3,tags3).get(0).getID()));
        //search by tags and type , will return Study Material that have tags equal or more that the taget tags set
        List<String> tags4 = new ArrayList<String>();
        tags4.add("Math");
        assertTrue("Set Theory".equals(dataWithFeature.filterByTypeAndTag(3,tags4).get(0).getID()));
        assertTrue("Calculus".equals(dataWithFeature.filterByTypeAndTag(3,tags4).get(1).getID()));

    }
}



