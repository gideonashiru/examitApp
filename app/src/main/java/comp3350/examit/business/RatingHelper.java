package comp3350.examit.business;

import comp3350.examit.persistence.RatingPersistence;
import comp3350.examit.utilities.AvgRating;
//using avgRating and db communcation
public class RatingHelper {
    static RatingPersistence RatingInstance;

    public RatingHelper (RatingPersistence DB){
        RatingInstance =  DB ;
    }

    //Read ratings from database
    //Input: Study Material ID
    //Return: Object of rating - int: number of people, double: average, optional string: ID
    public static double getRatingById(String smID){
        AvgRating result = null;

        //Access db to retrieve int: number of people, double: average, optional string: ID

        //Make them an object
        double returnRating = RatingInstance.getRating(smID);
        return returnRating;
    }
    public static int getNumOfPeopleRatedById(String smID){
        int returnNumOfPeopleRated = RatingInstance.getRatingPeople(smID);
        return returnNumOfPeopleRated;
    }

    //Input: A new rating and an ID
    //Return: void
    //Calculate the new avg and new number of people
    //insert it to db or update
    public static void setRatingById(String smID , double NewRating){
        AvgRating result = null;

        //Access db to retrieve int: number of people, double: average, optional string: ID

        //Make them an object




    }





}
