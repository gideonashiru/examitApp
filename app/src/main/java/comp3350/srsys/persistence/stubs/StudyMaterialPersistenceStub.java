package comp3350.srsys.persistence.stubs;

import java.util.ArrayList;
import java.util.List;

import comp3350.srsys.Study_Material.study_material;
import comp3350.srsys.objects.StudyGuide;
import comp3350.srsys.persistence.StudyMaterialPersistence;

public class StudyMaterialPersistenceStub implements StudyMaterialPersistence {
    private List<study_material> studyMaterials;

    public StudyMaterialPersistenceStub() {
        this.studyMaterials = new ArrayList<>();
        // Add some dummy data

    }

    @Override
    public List<study_material> getAllStudyMaterials() {
        return new ArrayList<>(studyMaterials);
    }

    @Override
    public study_material insertStudyMaterial(study_material material) {
        studyMaterials.add(material);
        return material;
    }

} 