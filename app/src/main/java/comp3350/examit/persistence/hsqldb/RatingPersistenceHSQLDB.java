package comp3350.examit.persistence.hsqldb;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//table name : Rating
// forgin key :  SMID
public class RatingPersistenceHSQLDB {

    private final String dbPath;
    public RatingPersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    //if return rating =0 , thats mean no one rate this study material before
    public int getRating(int StudyMaterialID){
        int rating =0 ;
        String query = "SELECT rate FROM Rating where SMID = ?";

        try (Connection conn = connection();
             PreparedStatement preparedStatement = conn.prepareStatement(query)) {

            preparedStatement.setInt(1,StudyMaterialID);

            ResultSet rs = preparedStatement.executeQuery();
            rating = rs.getInt("rate");
        }
        catch (SQLException e) {
            throw new PersistenceException("Error retrieving rating by materialId: " + StudyMaterialID, e);
        }
        return rating;
    }

}
