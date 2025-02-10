package comp3350.srsys.persistence;

import java.util.List;
import comp3350.srsys.objects.StudyGuide;

public interface StudyGuidePersistence {
    List<StudyGuide> getAllStudyGuides();
    StudyGuide insertStudyGuide(StudyGuide guide);
    StudyGuide updateStudyGuide(StudyGuide guide);
    void deleteStudyGuide(StudyGuide guide);

}
