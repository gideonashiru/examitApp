package comp3350.examit.persistence;

import java.util.List;
import comp3350.examit.objects.StudyGuide;

public interface StudyGuidePersistence {

    StudyGuide getStudyGuideById(String materialId); // GET A STUDY MATERIAL BY PASSING A MATERIAL ID
    List<StudyGuide> getAllStudyGuides();
    StudyGuide insertStudyGuide(StudyGuide guide);
    StudyGuide updateStudyGuide(StudyGuide oldGuide, StudyGuide newGuide);
    void deleteStudyGuide(StudyGuide guide);


}
