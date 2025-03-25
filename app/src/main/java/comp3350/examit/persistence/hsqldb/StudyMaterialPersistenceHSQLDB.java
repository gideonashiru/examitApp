package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;

import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.persistence.StudyMaterialPersistence;

public class StudyMaterialPersistenceHSQLDB implements StudyMaterialPersistence {
    private final String dbPath;

    public StudyMaterialPersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    // Establish connection
    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    // Convert a ResultSet row into a StudyMaterial object.
    // Here i convert the auto-generated int materialId to a String (to match the StudyMaterial constructor).
    private StudyMaterial studyMaterialFromResultSet(final ResultSet rs) throws SQLException {
        String materialId = rs.getString("materialId");
        String ownerId = rs.getString("owner");
        String owner = "";
        String sql = "SELECT username FROM users WHERE userId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, ownerId);
            try(ResultSet userQuery = pst.executeQuery()){
                if(userQuery.next()){
                    owner = userQuery.getString("username");
                }
            }
        }


        int materialType = rs.getInt("materialType");
        String title = rs.getString("title");
        return new StudyMaterial(materialId, owner, title, materialType);
    }

    @Override
    public String getStudyGuideByID(String itemID) throws SQLException {
        String result = null;
        String sql = "SELECT content FROM studyGuides WHERE materialID = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, itemID);
            try (ResultSet userQuery = pst.executeQuery()) {
                if (userQuery.next()) {
                    result = userQuery.getString("content");
                }
            }
        }
        return result;
    }


    @Override
    public ArrayList<StudyMaterial> getList() {
        ArrayList<StudyMaterial> materials = new ArrayList<>();
        String sql = "SELECT * FROM STUDYMATERIAL";
        try (Connection conn = connection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while(rs.next()){
                materials.add(studyMaterialFromResultSet(rs));
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        System.out.println(materials.size());
        return materials;
    }

    @Override
    public boolean insertStudyMaterial(StudyMaterial material) {
        // Insert only common fields.
        String sql = "INSERT INTO studyMaterial (owner, materialType) VALUES (?, ?)";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, material.getOwner());
            pst.setInt(2, material.getType());
            int affected = pst.executeUpdate();
            if(affected == 0) return false;
            // Optionally, update material's ID if needed:
            try(ResultSet rs = pst.getGeneratedKeys()){
                if(rs.next()){
                    // material.setID(String.valueOf(rs.getInt(1)));
                }
            }
            return true;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateStudyMaterial(StudyMaterial material) {
        String sql = "UPDATE studyMaterial SET owner = ?, materialType = ? WHERE materialId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, material.getOwner());
            pst.setInt(2, material.getType());
            pst.setInt(3, Integer.parseInt(material.getID()));
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteStudyMaterial(StudyMaterial material) {
        String sql = "DELETE FROM studyMaterial WHERE materialId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, Integer.parseInt(material.getID()));
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
