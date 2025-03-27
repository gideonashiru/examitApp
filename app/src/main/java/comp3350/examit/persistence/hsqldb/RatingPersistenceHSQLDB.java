package comp3350.examit.persistence.hsqldb;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import  comp3350.examit.persistence.RatingPersistence;
import comp3350.examit.objects.MockQuestion;
import comp3350.examit.objects.Mocktest;

//table name : rating
//auto id
// forgin key :  SMID
// third  colomn :rate
// forth colomn recording the  people  that rate the study material : ratedPeople
public class RatingPersistenceHSQLDB implements RatingPersistence{

    private final String dbPath;
    public RatingPersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    private Connection connection() throws SQLException {
        try {
            return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
        } catch (SQLException e) {
            throw new PersistenceException("Error connecting to database", e);
        }
    }

    //if return rating =0 , thats mean no one rate this study material before
    public double getRating(String StudyMaterialID){
        double rating =0 ;
        String query = "SELECT rate FROM rating where SMID = ?";

        try (Connection conn = connection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {

            preparedStatement.setString(1,StudyMaterialID);

            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                rating = rs.getDouble("rate");
            }

        }
        catch (SQLException e) {
            throw new PersistenceException("Error retrieving rating by materialId: " + StudyMaterialID, e);
        }
        return rating;
    }
    //get number people that rated  the studyMaterial
    public int getRatingPeople(String StudyMaterialID){
        int ratedPeople =0 ;
        String query = "SELECT ratedPeople FROM rating where SMID = ?";

        try (Connection conn = connection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {

            preparedStatement.setString(1,StudyMaterialID);

            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                ratedPeople = rs.getInt("ratedPeople");
            }

        }
        catch (SQLException e) {
            throw new PersistenceException("Error retrieving ratedPeople by materialId: " + StudyMaterialID, e);
        }
        return ratedPeople;
    }
    //update rating and ratedPeople
    //return boolean
    // if false than no rating record of that studymaterial  or  the sm does not exist
    //if true successfully implement

    public boolean updateRatingAndRatedPeople(double newRate , String StudyMaterialID) {

        String query = "UPDATE rating SET rate = ? WHERE SMID = ?";
        try (Connection conn = connection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {

            preparedStatement.setDouble(1, newRate);
            preparedStatement.setString(2,StudyMaterialID); // Set the testId parameter

            int rowsAffected = preparedStatement.executeUpdate(); //NOT UPDATING
            if (rowsAffected == 0) {
                //throw new PersistenceException("No rows updated. Check if StudyMaterialID exist -" + StudyMaterialID, null);
                return false;
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error updating rating result for: "+newRate, e);
        }
        String query2 = "SELECT ratedPeople FROM rating where SMID = ?";
        int query2return = 0;
        //update updateRatingPeople();
        try (Connection conn = connection();
             PreparedStatement preparedStatement = conn.prepareStatement(query2)) {

            preparedStatement.setString(1,StudyMaterialID); // Set the testId parameter

            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                query2return = rs.getInt("ratedPeople");
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error updating rating result for: "+newRate, e);
        }
        //update total people that rated the studymaterial
        //query2return
        updateRatingPeople(query2return+1,StudyMaterialID);

        return true;
    }
    // update rated user count by study material id
    private void updateRatingPeople(int newCountPeople , String StudyMaterialID) {

        String query = "UPDATE rating SET ratedPeople = ? WHERE SMID = ?";
        try (Connection conn = connection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {

            preparedStatement.setInt(1, newCountPeople);
            preparedStatement.setString(2,StudyMaterialID); // Set the testId parameter

            int rowsAffected = preparedStatement.executeUpdate(); //NOT UPDATING
            if (rowsAffected == 0) {
                throw new PersistenceException("No rows updated. Check if StudyMaterialID exist -" + StudyMaterialID, null);
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error updating rate result for: "+newCountPeople, e);
        }
    }

    public void insertRatingData(String StudyMaterialID , double rating , int newCountPeople){
        Connection conn;
        try {
            conn = connection();

            // Step 1: Insert into studyMaterial table with materialType = 3 (mocktest)
            String sqlRating = "INSERT INTO  rating (SMID, rate, ratedPeople) VALUES ( ?, ?, ?);";
            PreparedStatement ratingIn = conn.prepareStatement(sqlRating);
            ratingIn.setString(1, StudyMaterialID);
            ratingIn.setDouble(2, rating); // Ensure mocktest has a getOwner() method.
            ratingIn.setInt(3,  newCountPeople);


            int affected = ratingIn.executeUpdate();
            if (affected == 0) {
                conn.rollback();
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error inserting Rating with studyMaterial ID: "+StudyMaterialID, e);
        }
    }

    public void deleteRatingData(String StudyMaterialID){
        String sql = "DELETE FROM rating WHERE SMID = ?";

        try (Connection conn = connection();
             PreparedStatement psql = conn.prepareStatement(sql)) {
            psql.setString(1, StudyMaterialID);

            psql.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenceException("Error deleting rating data with studymaterial ID: "+StudyMaterialID, e);
        }
    }

}
