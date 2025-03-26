package comp3350.examit.business;

public class AvgRating {
    //study material ID
    String SMID;
    int numOfPeople;
    double currentRating;
    public AvgRating(String studyMaterialID, double currRating, int numOfPeople){
        SMID = studyMaterialID;
        this.numOfPeople=numOfPeople;
        currentRating=currRating;
    }
    //manually change currrating
    public void setcurrentRating(double currRating ){
        currentRating=currRating;
    }
    //manually change currrated people
    public void setRatedPeople(int numOfPeople ){
        this.numOfPeople=numOfPeople;
    }
    //manually change studyMaterialID
    public void setStudyMaterialID(String studyMaterialID ){
        SMID=studyMaterialID;
    }
    public void caculateNewAvgRating(int newRating ){
        double ratingaccumulate;
        numOfPeople = numOfPeople+1;
        ratingaccumulate = ratingaccumulate(currentRating,numOfPeople);
        currentRating =(ratingaccumulate+ newRating)/(numOfPeople);
    }
    private double ratingaccumulate(double avgRate , int numOFPeople){
        return avgRate*numOFPeople;
    }
    public double currentRating(){
        return currentRating;
    }
    //might no  need it since in the hsqldb persistence  , it auto updated the data
    public int currentRatedPeople(){
        return numOfPeople;
    }
}
