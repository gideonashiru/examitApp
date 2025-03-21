package comp3350.examit.persistence.stubs;

import java.util.List;
import java.util.ArrayList;

import comp3350.examit.objects.StudyGuide;
import comp3350.examit.persistence.StudyGuidePersistence;

public class StudyGuidePersistenceStub implements StudyGuidePersistence {
    public List<StudyGuide> studyGuides;

    public StudyGuidePersistenceStub() {
        this.studyGuides = new ArrayList<>();

        //Dummy Data
        studyGuides.add(new StudyGuide("COMP 3350 Notes","test", "## this is content"));
        studyGuides.add(new StudyGuide("My stuff","test", "## Here is some other content"));
    }

    @Override
    public StudyGuide getStudyGuideById(String materialId) {
        return null;
    }

    @Override
    public List<StudyGuide> getAllStudyGuides() {
        return new ArrayList<>(studyGuides);
    }

    @Override
    public StudyGuide insertStudyGuide(StudyGuide guide) {
        studyGuides.add(guide);
        return guide;
    }

    @Override
    public StudyGuide updateStudyGuide(StudyGuide oldGuide, StudyGuide newGuide) {
        int index;

        index = studyGuides.indexOf(oldGuide);
        if (index >= 0) {
            studyGuides.set(index, newGuide);
        }
        return studyGuides.get(index);
    }

    @Override
    public void deleteStudyGuide(StudyGuide guide) {
        int index;

        index = studyGuides.indexOf(guide);
        if (index >= 0) {
            studyGuides.remove(index);
        }
    }

    @Override
    public StudyGuide getStudyGuideByUserId(String owner) {
        return null;
    }
}
