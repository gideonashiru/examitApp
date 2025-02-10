package comp3350.srsys.persistence;

import java.util.List;
import comp3350.srsys.Study_Material.study_material;

public interface StudyMaterialPersistence {
    List<study_material> getAllStudyMaterials();
    study_material insertStudyMaterial(study_material material);
    study_material updateStudyMaterial(study_material material);
    void deleteStudyMaterial(study_material material);

} 