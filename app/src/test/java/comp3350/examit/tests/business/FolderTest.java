package comp3350.examit.tests.business;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.business.UserStudyMaterialTotalTags;
import comp3350.examit.business.MakeFolderByTags;
import comp3350.examit.business.FolderMaterialDisplay;
import comp3350.examit.objects.Folder;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Student;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.hsqldb.UserPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.StudyMaterialPersistenceHSQLDB;
import comp3350.examit.utilities.PasswordManager;

public class FolderTest {
    private final String dbPath = "db/ExamIt";
    //add user Tom and study material flash card and study guide


    //move it to test
    //if(EX){
    //    System.out.println("user added successfully");
    //}




    @Test
    public void testConstructor(){
        //set user
        User user1  = new Student("Tom","x@gmail.com",PasswordManager.hashPassword("password123"));
        //set study material 1
        StudyMaterial SM1 = new StudyGuide("Tom","Incompleteness", "Tom is no 1");
        ArrayList <String> SM1Tag = new ArrayList<>();
        SM1Tag.add("A");
        SM1Tag.add("B");
        SM1Tag.add("C");
        SM1.addTags(SM1Tag);
        //set study material 2
        StudyMaterial SM2 = new StudyGuide("Tom","gg", "tom is coooked");
        ArrayList <String> SM2Tag = new ArrayList<>();
        SM2Tag.add("A");
        SM2Tag.add("D");
        SM2.addTags(SM2Tag);
        //add this study material to user
        user1.addStudyMaterial(SM1);
        user1.addStudyMaterial(SM2);
        //check the unique tags finder for owner is correct or not
        UserStudyMaterialTotalTags A = new UserStudyMaterialTotalTags(user1);
        System.out.print(user1.getStudyMaterials());
        ArrayList<String> TagsArray = A.TagsInDB();
        ArrayList <String> fileTags = new ArrayList<>();
        fileTags.add("A");
        fileTags.add("B");
        fileTags.add("C");
        fileTags.add("D");
        assertEquals(TagsArray, fileTags);
        //check folder
        MakeFolderByTags UserFolder = new MakeFolderByTags(user1);
        UserFolder.MakeFolders();
        UserFolder.inputFoldersStudyMaterial();
        FolderMaterialDisplay Show = new FolderMaterialDisplay(UserFolder.returnFolderList());
        List<StudyMaterial> folderA = Show.returnStudyMaterialsInFolder("A");
        List<StudyMaterial> checkfolderlist = new ArrayList<>();
        checkfolderlist.add(SM1);
        checkfolderlist.add(SM2);
        assertEquals(folderA,checkfolderlist);

        List<StudyMaterial> folderB = Show.returnStudyMaterialsInFolder("B");
        List<StudyMaterial> checkfolderlist2 = new ArrayList<>();
        checkfolderlist2.add(SM1);
        assertEquals(folderB,checkfolderlist2);



    }

}
