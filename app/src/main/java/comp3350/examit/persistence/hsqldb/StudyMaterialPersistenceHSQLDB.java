package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.persistence.StudyMaterialPersistence;

public class StudyMaterialPersistenceHSQLDB implements StudyMaterialPersistence {

    private final String dbPath;

    public StudyMaterialPersistenceHSQLDB(final String dbPath) {
        this.dbPath = dbPath;
    }

    // Establish a connection to the HSQLDB database.
    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    // Convert a ResultSet row into a StudyMaterial object.
    private StudyMaterial studyMaterialFromResultSet(final ResultSet rs) throws SQLException {
        int materialId = rs.getInt("materialId");
        String owner = rs.getString("owner");
        int materialType = rs.getInt("materialType");

        // Convert the integer materialId to a String to match the StudyMaterial constructor.
        return new StudyMaterial(String.valueOf(materialId), owner, materialType);
    }


    public ArrayList<StudyMaterial> getList() {
        ArrayList<StudyMaterial> materials = new ArrayList<>();
        try (Connection conn = connection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM studyMaterial")) {
            while (rs.next()) {
                materials.add(studyMaterialFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return materials;
    }


    public boolean insertStudyMaterial(StudyMaterial material) {
        // Note: Since materialId is auto-generated, we do not insert it.
        String sql = "INSERT INTO studyMaterial (owner, materialType) VALUES (?, ?)";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, material.getOwner());
            pst.setInt(2, material.getType());
            int affectedRows = pst.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean updateStudyMaterial(StudyMaterial material) {
        // We update the study material based on its auto-generated materialId.
        String sql = "UPDATE studyMaterial SET owner = ?, materialType = ? WHERE materialId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, material.getOwner());
            pst.setInt(2, material.getType());
            // Convert the study material ID (stored as a String in the object) to an int.
            int mid = Integer.parseInt(material.getID());
            pst.setInt(3, mid);
            int affectedRows = pst.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean deleteStudyMaterial(StudyMaterial material) {
        String sql = "DELETE FROM studyMaterial WHERE materialId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            int mid = Integer.parseInt(material.getID());
            pst.setInt(1, mid);
            int affectedRows = pst.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
