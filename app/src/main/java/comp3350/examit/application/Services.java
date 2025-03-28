package comp3350.examit.application;

import comp3350.examit.objects.User;
import comp3350.examit.persistence.FlashCardPersistence;
import comp3350.examit.persistence.MocktestPersistence;
import comp3350.examit.persistence.RatingPersistence;
import comp3350.examit.persistence.StudyMaterialPersistence;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.TagPersistence;
import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.persistence.hsqldb.FlashCardPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.MocktestPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.StudyGuidePersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.StudyMaterialPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.TagPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.UserPersistenceHSQLDB;
import comp3350.examit.persistence.hsqldb.RatingPersistenceHSQLDB;
import comp3350.examit.persistence.stubs.FlashCardPersistenceStub;
import comp3350.examit.persistence.stubs.MocktestPersistenceStub;
import comp3350.examit.persistence.stubs.StudyGuidePersistenceStub;

public class Services {
    private static FlashCardPersistence flashCardPersistence = null;
    private static StudyGuidePersistence studyGuidePersistence = null;
    private static StudyMaterialPersistence studyMaterialPersistence = null;
    private static UserPersistence userPersistence = null;
    private static MocktestPersistence mocktestPersistence = null;
    private static User CurrentUser = null ;
    private static TagPersistence tagPersistence = null;
    private static RatingPersistence ratingPersistence = null;
    public static synchronized FlashCardPersistence getFlashCardStubPersistence() {
        if (flashCardPersistence == null)
            flashCardPersistence = new FlashCardPersistenceStub();


        return flashCardPersistence;
    }

    public static synchronized StudyGuidePersistence getStudyGuidePersistence() {
        if (studyGuidePersistence == null) {
            studyGuidePersistence = new StudyGuidePersistenceHSQLDB(Main.getDBPathName());
        }

        return studyGuidePersistence;
    }

    public static synchronized FlashCardPersistence getFlashCardDBPersistence() {

        if (flashCardPersistence == null)
            flashCardPersistence = new FlashCardPersistenceHSQLDB(Main.getDBPathName());


        return flashCardPersistence;
    }

    public static synchronized StudyMaterialPersistence getScPersistence() {
        if (studyMaterialPersistence == null) {
            studyMaterialPersistence = new StudyMaterialPersistenceHSQLDB(Main.getDBPathName());
        }

        return studyMaterialPersistence;
    }

    public static synchronized MocktestPersistence getMocktestDBPersistence() {

        if (mocktestPersistence == null) {
            mocktestPersistence = new MocktestPersistenceHSQLDB(Main.getDBPathName());
        }
        return mocktestPersistence;
    }
    public static synchronized MocktestPersistence getMocktestStubPersistence() {

        if (mocktestPersistence == null) {
            mocktestPersistence = new MocktestPersistenceStub();
        }
        return mocktestPersistence;
    }

    public static UserPersistence getUserPersistence() {
        if (userPersistence == null) {

            userPersistence = new UserPersistenceHSQLDB(Main.getDBPathName());  // Create instance only once
        }
        return userPersistence;
    }

    public static TagPersistence getTagPersistence() {
        if (tagPersistence == null) {

            tagPersistence = new TagPersistenceHSQLDB(Main.getDBPathName());  // Create instance only once
        }
        return tagPersistence;
    }
    public static RatingPersistence getRatingPersistence() {
        if (ratingPersistence == null) {

            ratingPersistence = new RatingPersistenceHSQLDB(Main.getDBPathName());  // Create instance only once
        }
        return ratingPersistence;
    }

    public static void setCurrentUser(User theCurrentUser){
        CurrentUser = theCurrentUser;
    }
    public static User getCurrentUser(){
        return CurrentUser ;
    }
}
