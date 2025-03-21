package comp3350.examit.persistence.stubs;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.StudyMaterialPersistence;

public class StudyMaterialPersistenceStub implements StudyMaterialPersistence {

    private ArrayList<StudyMaterial> studyMaterials;

    public StudyMaterialPersistenceStub() {
        studyMaterials = new ArrayList<>();

        // Constructor signature: StudyMaterial(String nSID, String creator, String title, int type)
        // So here, "Quantum" is the SID, "Planck" is the owner, "1" is the title, and 1 is the type.
        StudyMaterial testItem1 = new StudyMaterial("Quantum", "Planck", "1", 1);
        StudyMaterial testItem2 = new StudyMaterial("Relativity", "Einstein", "1", 2);
        StudyMaterial testItem3 = new StudyMaterial("Set Theory", "Contor", "1", 3);
        StudyMaterial testItem4 = new StudyMaterial("Calculus", "Newton", "1", 3);
        StudyMaterial testItem5 = new StudyMaterial("Incompleteness", "Godel", "1", 1);

        studyMaterials.add(testItem1);
        studyMaterials.add(testItem2);
        studyMaterials.add(testItem3);
        studyMaterials.add(testItem4);
        studyMaterials.add(testItem5);

        // Now create Tag objects instead of Strings
        List<Tag> tagsForItem1 = new ArrayList<>();
        tagsForItem1.add(new Tag(testItem1.getID(), "Physics"));
        tagsForItem1.add(new Tag(testItem1.getID(), "Modern Physics"));
        tagsForItem1.add(new Tag(testItem1.getID(), "Quantum Theory"));
        tagsForItem1.add(new Tag(testItem1.getID(), "Photon"));
        testItem1.addTags(tagsForItem1);

        List<Tag> tagsForItem2 = new ArrayList<>();
        tagsForItem2.add(new Tag(testItem2.getID(), "Physics"));
        tagsForItem2.add(new Tag(testItem2.getID(), "Modern Physics"));
        tagsForItem2.add(new Tag(testItem2.getID(), "Special Relativity"));
        tagsForItem2.add(new Tag(testItem2.getID(), "General Relativity"));
        testItem2.addTags(tagsForItem2);

        List<Tag> tagsForItem3 = new ArrayList<>();
        tagsForItem3.add(new Tag(testItem3.getID(), "Math"));
        tagsForItem3.add(new Tag(testItem3.getID(), "Modern Mathematics"));
        tagsForItem3.add(new Tag(testItem3.getID(), "Axiomatic Set Theory"));
        tagsForItem3.add(new Tag(testItem3.getID(), "Russel's Paradox"));
        testItem3.addTags(tagsForItem3);

        List<Tag> tagsForItem4 = new ArrayList<>();
        tagsForItem4.add(new Tag(testItem4.getID(), "Math"));
        tagsForItem4.add(new Tag(testItem4.getID(), "Calculus"));
        tagsForItem4.add(new Tag(testItem4.getID(), "Infinitesimal"));
        tagsForItem4.add(new Tag(testItem4.getID(), "Second Crisis of Math"));
        testItem4.addTags(tagsForItem4);

        List<Tag> tagsForItem5 = new ArrayList<>();
        tagsForItem5.add(new Tag(testItem5.getID(), "Math"));
        tagsForItem5.add(new Tag(testItem5.getID(), "First Order Logic"));
        tagsForItem5.add(new Tag(testItem5.getID(), "Logic"));
        tagsForItem5.add(new Tag(testItem5.getID(), "Hilbert"));
        testItem5.addTags(tagsForItem5);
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
    public StudyMaterial getStudyMaterialById(String materialId) {
        return null;
    }
    @Override
    public ArrayList<Tag> getTagsByMaterialId(String materialId) {
        return null;
    }
}
