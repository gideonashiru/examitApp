package comp3350.examit.business;

public class avgRating {
    int numOfPeople;
    double currentRating;
    avgRating(double currRating,int numOfPeople){
        this.numOfPeople=numOfPeople;
        currentRating=currRating;
    }
    public void caculateNewAvgRating(int  newRating ){
    double ratingaccumulate;
    numOfPeople = numOfPeople+1;
    ratingaccumulate = ratingaccumulate(currentRating,numOfPeople);
    currentRating =(ratingaccumulate+ newRating)/(numOfPeople);
    }
    private double ratingaccumulate(double avgRate , int numOFPeople){
        return avgRate*numOFPeople;
    }
}
