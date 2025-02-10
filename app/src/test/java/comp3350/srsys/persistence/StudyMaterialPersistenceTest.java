package comp3350.srsys.persistence;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import comp3350.srsys.objects.StudyGuide;
import comp3350.srsys.Study_Material.study_material;
import comp3350.srsys.persistence.stubs.StudyMaterialPersistenceStub;

public class StudyMaterialPersistenceTest {
    private StudyMaterialPersistence persistence;

    @Before
    public void setUp() {
        persistence = new StudyMaterialPersistenceStub();
    }

    @Test
    public void testGetAllStudyMaterials() {
        assertEquals(2, persistence.getAllStudyMaterials().size());
    }

    @Test
    public void testInsertStudyMaterial() {
        final study_material newMaterial = new StudyGuide("New Guide", "Content");
        persistence.insertStudyMaterial(newMaterial);
        assertEquals(3, persistence.getAllStudyMaterials().size());
    }
} 