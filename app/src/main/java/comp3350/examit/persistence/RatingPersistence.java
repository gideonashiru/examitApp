package comp3350.examit.persistence;

public interface RatingPersistence {

    //get current rating by study material id
    public int getRating(int StudyMaterialID) ;
    //get current rated user count by study material id
    public int getRatingPeople(int StudyMaterialID);
    // update rating by study  material id
    public void changeRating(int StudyMaterialID) ;
    // update rated user count by study material id
    public void changeRatingPeople(int StudyMaterialID);


}
