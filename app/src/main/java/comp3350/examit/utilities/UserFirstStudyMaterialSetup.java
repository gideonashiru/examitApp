//this class is get all study material from db , and put it into curr user study material list ,
//since everytime the application start the sm list in the user is empty , this class is needed
// and this class should be only call onces
package comp3350.examit.utilities;

import java.util.List;

import comp3350.examit.application.Services;
import comp3350.examit.objects.FlashCardSet;
import comp3350.examit.objects.Mocktest;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Tag;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.MocktestPersistence;
import comp3350.examit.persistence.RatingPersistence;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.StudyMaterialPersistence;
import comp3350.examit.persistence.TagPersistence;

public class UserFirstStudyMaterialSetup {

    private static StudyMaterialPersistence SM =  initializeStudyMaterialPersistence();
    private static TagPersistence TagDB = initializeTagPersistence();
    private static FlashCardPersistence FlashCardDB = initializeFlashCardPersistence();
    private static StudyGuidePersistence SGDB =  initializeStudyGuidePersistence();
    private static MocktestPersistence MockTestDB = initializeMocktestPersistence();
    private static boolean isFirstLoad = true;
    private static User CurrUser = initializeUser();

    private static StudyMaterialPersistence initializeStudyMaterialPersistence() {
        return Services.getScPersistence();
    }
    private static TagPersistence initializeTagPersistence() {
        return Services.getTagPersistence();
    }
    private static FlashCardPersistence initializeFlashCardPersistence() {
        return Services.getFlashCardDBPersistence();
    }
    private static StudyGuidePersistence initializeStudyGuidePersistence() {
        return Services.getStudyGuidePersistence();
    }
    private static MocktestPersistence initializeMocktestPersistence() {
        return Services.getMocktestDBPersistence();
    }
    private static User initializeUser() {
        return Services.getCurrentUser();
    }

    public static void manuallySetDB ( StudyMaterialPersistence SMDB,
                                       TagPersistence nTagDB ,
                                       FlashCardPersistence nFlashCardDB ,
                                       StudyGuidePersistence nSGDB ,
                                       MocktestPersistence nMockTestDB ,
                                       User nCurrUser){
        SM=SMDB;
        TagDB =nTagDB;
        FlashCardDB =nFlashCardDB;
        SGDB =nSGDB;
        MockTestDB=nMockTestDB;
        CurrUser=nCurrUser;


    }
    private static void setIsFistLoadTofalse(){
        isFirstLoad= false;
    }
    private static boolean checkSetUpState(){
        boolean returnBoolean = true;
        if(!isFirstLoad){
            returnBoolean= false;

        }
        return returnBoolean;
    }
    public static void UserDataSetUp() {
        if (SM == null || TagDB == null || FlashCardDB == null || SGDB == null || MockTestDB == null || CurrUser == null) {
            throw new IllegalStateException("UserFirstStudyMaterialSetup is not initialized properly. Database not set properly. please call UserFirstStudyMaterialSetup.manuallySetDB to set up the needed information");
        }
        if(checkSetUpState()){
            List<StudyMaterial> DBSM = SM.getList();
            for (int i = 0; i < DBSM.size(); i++) {
                StudyMaterial sm = DBSM.get(i);
                String smID = sm.getID();
                if (sm.getOwner().equals(CurrUser.getUsername())) {
                    //get tags form the tags table first
                    //then put tags back into the study material
                    List<Tag> currSMTags = TagDB.getTagsByMaterialId(smID);
                    //if the study material is fleshcard  set add freshcard in it m if it is StudyMaterial add study material
                    // 1-flashcardset, 2-study guide, 3-mockTest
                    int smtype = sm.getType();
                    if (smtype == 1) {
                        FlashCardSet trueSM = FlashCardDB.getFlashCardFromMatId(smID);
                        trueSM.addTags(currSMTags);
                        CurrUser.addStudyMaterial(trueSM);
                    } else if (smtype == 2) {
                        StudyGuide trueSM = SGDB.getStudyGuideById(smID);
                        trueSM.addTags(currSMTags);
                        CurrUser.addStudyMaterial(trueSM);
                    } else if (smtype == 3) {
                        Mocktest trueSM = MockTestDB.getMocktestById(smID);
                        trueSM.addTags(currSMTags);
                        CurrUser.addStudyMaterial(trueSM);
                    }
                }
            }
            setIsFistLoadTofalse();
        }
    }
}
