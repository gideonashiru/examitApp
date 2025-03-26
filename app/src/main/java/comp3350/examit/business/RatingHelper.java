package comp3350.examit.business;


import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.persistence.RatingPersistence;
import comp3350.examit.persistence.StudyMaterialPersistence;
import comp3350.examit.utilities.AvgRating;
//using avgRating and db communcation
public class RatingHelper {
    static RatingPersistence RatingInstance;
    static StudyMaterialPersistence StudyMaterialInstance;

    public RatingHelper (RatingPersistence RatingDB, StudyMaterialPersistence SMDB){
        RatingInstance =  RatingDB ;
        StudyMaterialInstance = SMDB;
    }

    //return rating of the study material by materialID
    // return -1 means fail
    public static double getRatingById(String smID){

        double returnRating = -1;
        returnRating = RatingInstance.getRating(smID);
        return returnRating;
    }
    // return people that rated the study material by materialID
    // return -1 means fail
    //if  it return -1 just display rating =0 user =0;
    public static int getNumOfPeopleRatedById(String smID){
        int returnNumOfPeopleRated = -1;
        returnNumOfPeopleRated = RatingInstance.getRatingPeople(smID);
        return returnNumOfPeopleRated;
    }

    //Input: A new rating and an ID
    //Return: void
    //Calculate the new avg and new number of people
    //insert it to db or update
    public static void setRatingById(String smID , double NewAvgRating){
        //Access db to retrieve int: number of people, double: average, optional string: ID

        //Make them an object

        //first retreat data form db
        double oldAvgRating =  RatingInstance.getRating(smID);
        int OldPeopleCount  =  RatingInstance.getRatingPeople(smID);
        //second call the helper class to calculate new avg rating
        double resultArray[] = AvgRating.calculateNewAvgRating(NewAvgRating,oldAvgRating,OldPeopleCount);
        double newRating = resultArray[0];
        //this line is not needed, since updateRatingAndRatedPeople will auto update the count of people : int newNumOfPeople = (int)resultArray[1];
        //finally update data in the db
        boolean isThereRecord = RatingInstance.updateRatingAndRatedPeople(newRating,smID);
        //if it return false thats mean there is not rating record of the studyMaterial
        //might want to check it
        if(isThereRecord==false){
            StudyMaterial A = StudyMaterialInstance.getStudyMaterialById(smID);
            //if  there is the studyMaterial , insert the new rating and count of rated people
            // at this case count of people =1
            if(A != null && A.getID().equals(smID)){
                RatingInstance.insertRatingData(smID,NewAvgRating,1);
            }
        }



    }





}
