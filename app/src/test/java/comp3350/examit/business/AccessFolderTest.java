package comp3350.examit.business;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.Tags;

import static org.junit.Assert.assertEquals;

import static comp3350.examit.utilities.UserFirstStudyMaterialSetup.UserDataSetUp;
import static comp3350.examit.utilities.UserFirstStudyMaterialSetup.manuallySetDB;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
import comp3350.examit.utils.TestUtils;

public class AccessFolderTest {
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
        Folders  = new Folder();

        //user data(SM) setup
        manuallySetDB(SM,TagDB,FlashCardDB,SGDB,MockTestDB,CurrUser);
        UserDataSetUp();
        //folder setup
        MakeFolderByTags UserFolder = new MakeFolderByTags(CurrUser);
        UserFolder.MakeFolders();
        UserFolder.inputFoldersStudyMaterial();
        FolderMaterialDisplay Show = new FolderMaterialDisplay(UserFolder.returnFolderList());
        this.Folders = Show.returnFolders();



    }
    @Test
    //test size of the current folders list
    public void test1() {
            int sizeOfFolder = Folders.returnfoldersLength();
            assertEquals(1,sizeOfFolder);
    }
    @Test
    //test  folder name return
    public void test2(){
        assertEquals("study",Folders.returnfolderName(0));
    }
    @Test
    //test folder creation
    public void test3(){
        //tags name = B
        Folders.createfolder("B");
        //total number of folder should be 2 rn
        int sizeOfFolder = Folders.returnfoldersLength();
        assertEquals(2,sizeOfFolder);
    }
    @Test
    //test the function inserting a study material into a folder
    public void test4(){
        //create folder B first
        Folders.createfolder("B");
        //add studymaterial into the folder B created in test3
        StudyMaterial newSM =  new StudyMaterial("CC","Alice","title1",1);
        Tag newTags = new Tag("CC","B");
        newSM.addTag(newTags);
        Folders.FavourtingStudyMaterial("B",newSM);
        //get the study material form folder B , which should return the newSM for us
        List<StudyMaterial> A = Folders.returnfolderStudyMaterials("B");
        assertEquals("Alice",A.get(0).getOwner());
        assertEquals("title1",A.get(0).getTitle());
    }
    @After
    public void tearDown() {
        // Delete the temporary DB file after the test finishes to clean up
        this.tempDB.delete();
    }

}