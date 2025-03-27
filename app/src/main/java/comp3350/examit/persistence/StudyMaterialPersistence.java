package comp3350.examit.persistence;
import java.sql.SQLException;
import java.util.ArrayList;
import comp3350.examit.objects.StudyMaterial;

public interface StudyMaterialPersistence {
    ArrayList<StudyMaterial> getList();
    boolean insertStudyMaterial(StudyMaterial material);
    boolean updateStudyMaterial(StudyMaterial material);
    boolean deleteStudyMaterial(StudyMaterial material);
    String getStudyGuideByID(String itemID) throws SQLException;

    StudyMaterial getStudyMaterialById(String materialId);
}
