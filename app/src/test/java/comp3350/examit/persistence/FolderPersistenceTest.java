package comp3350.examit.persistence;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.application.Services;
import comp3350.examit.business.FlashCardSet;
import comp3350.examit.business.FolderMaterialDisplay;
import comp3350.examit.business.MakeFolderByTags;
import comp3350.examit.business.UserStudyMaterialTotalTags;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.Folder;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.Student;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
//import comp3350.examit.objects.TestQuestion;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.stubs.StudyGuidePersistenceStub;

public class FolderPersistenceTest {

    private StudyMaterialPersistence persistence;
    private StudyGuidePersistence StudyGuidep;
    private FlashCardPersistence FlashCardp;
    private ArrayList<String> FoldersNameList;
    private Folder Folders;
    private User CurrUser;
    @Before
    public void setUp() {
        CurrUser = new Student("Planck", "Planck@gmail.com", "password112233");
        persistence =  Services.getScPersistence();
        //FlashCardp = Services.getFcPersistence();
    }

    @Test
    public void testGetAllStudyMaterial() {

            //demo flashcard add , not added in the db i think
        FlashCard flashCard1 = new FlashCard("Hi","hello");
        FlashCard flashCard2 = new FlashCard("HIIII","hello");
        //FlashCardSet cardSet = new FlashCardSet("COMP 3350 MIDTERM");
        //cardSet.addFlashcard(flashCard1);
       // cardSet.addFlashcard(flashCard2);
        //System.out.println(cardSet.getDeckName());
       // FlashCardp.insertCardSet(cardSet);

        //List<FlashCardSet> cardSet2 = FlashCardp.getFlashCardsSets();
        //assertEquals(1, cardSet2.size());
       // System.out.println("ggg");
        //System.out.println(cardSet2);
        //after adding the studymaterial into db , i have to manually add it into the user studyMaterial arraylist
        /*
        for(int i=0;i<cardSet2.size();i++){
            CurrUser.addStudyMaterial(cardSet2.get(i));
        }

        FoldersNameList = new ArrayList<>();
        MakeFolderByTags UserFolder = new MakeFolderByTags(CurrUser);
        UserFolder.MakeFolders();
        UserFolder.inputFoldersStudyMaterial();
        FolderMaterialDisplay Show = new FolderMaterialDisplay(UserFolder.returnFolderList());
        Folders = Show.returnFolders();

        assertEquals(1, Folders.returnfoldersLength());

        /*
        persistence.deleteStudyMaterial(cardSet);
        persistence.deleteStudyMaterial(mocktest);
        //and as if user remove any Studymaterial , the user  .remove function will call at the same time
        for(int i=0;i<A.size();i++){
            CurrUser.removeStudyMaterial(A.get(i));
        }

        FoldersNameList = new ArrayList<>();

        MakeFolderByTags UserFolder2 = new MakeFolderByTags(CurrUser);
        UserFolder2.MakeFolders();
        UserFolder2.inputFoldersStudyMaterial();
        FolderMaterialDisplay Show2 = new FolderMaterialDisplay(UserFolder2.returnFolderList());
        Folders = Show2.returnFolders();
        assertEquals(0, Folders.returnfoldersLength());
        */

    }



}
