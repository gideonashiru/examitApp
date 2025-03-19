package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.persistence.StudyMaterialPersistence;

public class StudyMaterialPersistenceHSQLDB implements StudyMaterialPersistence {
    private final String dbPath;

    public StudyMaterialPersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    // Establish connection to the HSQLDB database.
    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    /**
     * Converts a ResultSet row into a StudyMaterial object.
     * Since the materialId is stored as a VARCHAR in the DB, we use rs.getString.
     */
    private StudyMaterial studyMaterialFromResultSet(final ResultSet rs) throws SQLException {
        // Retrieve materialId as a String
        String materialId = rs.getString("materialId");
        // Get owner ID from studyMaterial table; then, look up the username from the users table.
        String ownerId = rs.getString("owner");
        String owner = "";
        String sql = "SELECT username FROM users WHERE userId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, ownerId);
            try (ResultSet userQuery = pst.executeQuery()){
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
    public ArrayList<StudyMaterial> getList() {
        ArrayList<StudyMaterial> materials = new ArrayList<>();
        String sql = "SELECT * FROM studyMaterial";
        try (Connection conn = connection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while(rs.next()){
                materials.add(studyMaterialFromResultSet(rs));
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return materials;
    }

    @Override
    public boolean insertStudyMaterial(StudyMaterial material) {
        // Since the materialId is generated in the code (using UUID) and stored in the object,
        // we simply insert it as a string.
        String sql = "INSERT INTO studyMaterial (materialId, owner, title, materialType) VALUES (?, ?, ?, ?)";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, material.getID());
            pst.setString(2, material.getOwner());
            pst.setString(3, material.getTitle());
            pst.setInt(4, material.getType());
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateStudyMaterial(StudyMaterial material) {
        // Update using the materialId as a String.
        String sql = "UPDATE studyMaterial SET owner = ?, title = ?, materialType = ? WHERE materialId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, material.getOwner());
            pst.setString(2, material.getTitle());
            pst.setInt(3, material.getType());
            pst.setString(4, material.getID());
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteStudyMaterial(StudyMaterial material) {
        // Delete using the materialId as a String.
        String sql = "DELETE FROM studyMaterial WHERE materialId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, material.getID());
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
