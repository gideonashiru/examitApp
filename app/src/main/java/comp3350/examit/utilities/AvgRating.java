package comp3350.examit.utilities;

public class AvgRating {

    // u will have to change it the type of num Of people yourself
    public static double[] caculateNewAvgRating(double newRating ,double oldRating ,int oldNumberOfPeople ){
        double ratingaccumulate;
        int numOfPeople = oldNumberOfPeople;
        ratingaccumulate = ratingaccumulate(oldRating,numOfPeople);
        double newCurrentRating =(ratingaccumulate+ newRating)/(numOfPeople+1);
        double[] returnArray = new double[]{newCurrentRating,numOfPeople+1};
        return returnArray;
    }
    private static double ratingaccumulate(double avgRate, int numOFPeople){
        return avgRate*numOFPeople;
    }

}
