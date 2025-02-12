package comp3350.examit.persistence;
import java.util.ArrayList;
import comp3350.examit.objects.StudyMaterial;

public interface StudyMaterialPersistence {
    ArrayList<StudyMaterial> getList();
}
