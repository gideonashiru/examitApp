package comp3350.examit.business;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import comp3350.examit.application.Services;
import comp3350.examit.objects.FlashCardSet;
import comp3350.examit.objects.Folder;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.User;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.MocktestPersistence;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.StudyMaterialPersistence;
import comp3350.examit.persistence.TagPersistence;
import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.persistence.hsqldb.FlashCardPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.MocktestPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.StudyGuidePersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.StudyMaterialPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.TagPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.UserPersistenceHSQLDB;
import comp3350.examit.utilities.PasswordManager;
import comp3350.examit.utils.TestUtils;

public class FolderTest {
    private UserPersistence UserDB;
    private StudyMaterialPersistence SM;
    private TagPersistence TagDB;
    private FlashCardPersistence FlashCardDB;
    private StudyGuidePersistence SGDB;
    private MocktestPersistence MockTestDB;
    private  User CurrUser;
    private Folder Folders ;

    private File tempDB;


    @Before
    public void setUp() throws IOException {
        // Copy the test DB to a temporary file so tests run against a fresh DB instance
        this.tempDB = TestUtils.copyDB();
        //DataBaseSetup
        this.UserDB = new UserPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
        this.SM = new StudyMaterialPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
        TagDB =new TagPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
        FlashCardDB = new FlashCardPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
        SGDB = new StudyGuidePersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
        MockTestDB  = new MocktestPersistenceHSQLDB(tempDB.getAbsolutePath().replace(".script", ""));
        CurrUser = UserDB.getUserByEmail("alice@example.com");

        //user data(SM) setup
        List<StudyMaterial> DBSM = SM.getList();
        for (int i=0 ; i< DBSM.size();i++) {
            StudyMaterial sm = DBSM.get(i);
            String smID  = sm.getID();
            if (sm.getOwner().equals(CurrUser.getUsername())) {
                //get tags form the tags table first
                //then put tags back into the study material
                List<Tag> currSMTags= TagDB.getTagsByMaterialId(smID);
                //if the study material is fleshcard  set add freshcard in it m if it is StudyMaterial add study material
                // 1-flashcardset, 2-study guide, 3-mockTest
                int smtype = sm.getType();
                if(smtype==1){
                    FlashCardSet trueSM = FlashCardDB.getFlashCardFromMatId(smID);
                    trueSM.addTags(currSMTags);
                    CurrUser.addStudyMaterial(trueSM);
                }
                else if(smtype==2){
                    StudyGuide trueSM = SGDB.getStudyGuideById(smID);
                    trueSM.addTags(currSMTags);
                    CurrUser.addStudyMaterial(trueSM);
                }
                else if(smtype==3){
                    Mocktest trueSM = MockTestDB.getMocktestById(smID);
                    trueSM.addTags(currSMTags);
                    CurrUser.addStudyMaterial(trueSM);
                }
            }
        }
        //folder setup
        UserStudyMaterialTotalTags A = new UserStudyMaterialTotalTags(CurrUser);
        ArrayList<String> FoldersNameList = new ArrayList<>();
        // Call the correct method (with a lowercase 't')
        ArrayList<Tag> tagObjects = A.tagsInDB();
        // Convert Tag objects to String names
        for (Tag t : tagObjects) {
            FoldersNameList.add(t.getTag());
        }

        MakeFolderByTags UserFolder = new MakeFolderByTags(CurrUser);
        UserFolder.MakeFolders();
        UserFolder.inputFoldersStudyMaterial();
        FolderMaterialDisplay Show = new FolderMaterialDisplay(UserFolder.returnFolderList());
        Folders = Show.returnFolders();
    }
    @Test
    public void test1() {
            int sizeOfFolder = Folders.returnfoldersLength();
            assertEquals(1,sizeOfFolder);
    }
    @Test
    public void test2(){
        assertEquals("study",Folders.returnfolderName(0));
    }
    @After
    public void tearDown() {
        // Delete the temporary DB file after the test finishes to clean up
        this.tempDB.delete();
    }

}