package comp3350.examit.business;


import comp3350.examit.persistence.RatingPersistence;
import comp3350.examit.utilities.AvgRating;
//using avgRating and db communcation
public class RatingHelper {
    static RatingPersistence RatingInstance;

    public RatingHelper (RatingPersistence DB){
        RatingInstance =  DB ;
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
        int OldPoepleCount  =  RatingInstance.getRatingPeople(smID);
        //second call the helper class to caculate new avg rating
        double resultArray[] = AvgRating.caculateNewAvgRating(NewAvgRating,oldAvgRating,OldPoepleCount);
        double newRating = resultArray[0];
        int newNumOfPeople = (int)resultArray[1];
        //finally update data in the db
        RatingInstance.updateRatingAndRatedPeople(newRating,smID);



    }





}
