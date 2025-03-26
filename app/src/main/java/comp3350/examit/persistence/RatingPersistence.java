package comp3350.examit.persistence;


public interface RatingPersistence {

    //get current rating by study material id
    public double getRating(String StudyMaterialID) ;
    //get current rated user count by study material id
    public int getRatingPeople(String StudyMaterialID);
    // update rating by study  material id
    public void updateRating(double newRate , String StudyMaterialID) ;
    // update rated user count by study material id
    public void updateRatingPeople(int newCountPeople , String StudyMaterialID);
    //insert new rating data
    public void insertRatingData(String StudyMaterialID , double rating , int newCountPeople );
    //delete exist rating  data
    public void deleteRatingData(String StudyMaterialID );


}
