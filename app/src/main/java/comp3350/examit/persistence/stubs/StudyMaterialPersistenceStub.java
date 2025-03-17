package comp3350.examit.persistence.stubs;

import java.sql.SQLException;
import java.util.ArrayList;

import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.persistence.StudyMaterialPersistence;

public class StudyMaterialPersistenceStub implements StudyMaterialPersistence {
    private ArrayList<StudyMaterial> studyMaterials;

    public StudyMaterialPersistenceStub() {
        studyMaterials = new ArrayList<>();
        StudyMaterial testItem1 = new StudyMaterial("Quantum", "Planck", "1", 1);
        StudyMaterial testItem2 = new StudyMaterial("Relativity", "Einstein","1", 2);
        StudyMaterial testItem3 = new StudyMaterial("Set Theory", "Contor", "1",3);
        StudyMaterial testItem4 = new StudyMaterial("Calculus", "Newton", "1",3);
        StudyMaterial testItem5 = new StudyMaterial("Incompleteness", "Godel", "1",1);

        studyMaterials.add(testItem1);
        studyMaterials.add(testItem2);
        studyMaterials.add(testItem3);
        studyMaterials.add(testItem4);
        studyMaterials.add(testItem5);

        ArrayList<String> tags = new ArrayList<String>();
        tags.add("Physics");
        tags.add("Modern Physics");
        tags.add("Quantum Theory");
        tags.add("Photon");
        testItem1.addTags(tags);

        tags = new ArrayList<String>();
        tags.add("Physics");
        tags.add("Modern Physics");
        tags.add("Special Relativity");
        tags.add("General Relativity");
        testItem2.addTags(tags);

        tags = new ArrayList<String>();
        tags.add("Math");
        tags.add("Modern Mathematics");
        tags.add("Axiomatic Set Theory");
        tags.add("Russel's Paradox");
        testItem3.addTags(tags);

        tags = new ArrayList<String>();
        tags.add("Math");
        tags.add("Calculus");
        tags.add("Infinitesimal");
        tags.add("Second Crisis of Math");
        testItem4.addTags(tags);

        tags = new ArrayList<String>();
        tags.add("Math");
        tags.add("First Order Logic");
        tags.add("Logic");
        tags.add("Hilbert");
        testItem5.addTags(tags);



    }

    @Override
    public ArrayList<StudyMaterial> getList() {
        return studyMaterials;
    }

    @Override
    public boolean insertStudyMaterial(StudyMaterial material) {
        return false;
    }

    @Override
    public boolean updateStudyMaterial(StudyMaterial material) {
        return false;
    }

    @Override
    public boolean deleteStudyMaterial(StudyMaterial material) {
        return false;
    }

    @Override
    public String getStudyGuideByID(String itemID) throws SQLException {
        return "";
    }
}
