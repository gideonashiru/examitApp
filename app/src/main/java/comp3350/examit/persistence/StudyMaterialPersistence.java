package comp3350.examit.persistence;
import java.util.ArrayList;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Tag;

public interface StudyMaterialPersistence {
    ArrayList<StudyMaterial> getList();
    boolean insertStudyMaterial(StudyMaterial material);
    boolean updateStudyMaterial(StudyMaterial material);
    boolean deleteStudyMaterial(StudyMaterial material);
    public StudyMaterial getStudyMaterialById(String materialId);
    ArrayList<Tag> getTagsByMaterialId(String materialId);

}
