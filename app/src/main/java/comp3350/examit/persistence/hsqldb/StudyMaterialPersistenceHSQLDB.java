package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;

import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.StudyMaterialPersistence;

public class StudyMaterialPersistenceHSQLDB implements StudyMaterialPersistence {

    private final String dbPath;

    public StudyMaterialPersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    // Establish a connection to the HSQLDB database.
    private Connection connection() {
        try {
            return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
        } catch (SQLException e) {
            throw new PersistenceException("Error connecting to database", e);
        }
    }

    /**
     * Converts a ResultSet row into a StudyMaterial object.
     * materialId is retrieved as a String because it is stored as VARCHAR in the DB.
     */
    private StudyMaterial studyMaterialFromResultSet(final ResultSet rs) throws SQLException {
        // Retrieve the materialId as a String.
        String materialId = rs.getString("materialId");
        // Retrieve the owner from studyMaterial table, then look up the username from the users table.
        String ownerId = rs.getString("owner");
        String owner = "";
        String sql = "SELECT username FROM users WHERE userId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, ownerId);
            try (ResultSet userQuery = pst.executeQuery()){
                if (userQuery.next()){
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
        String sql = "SELECT * FROM studyMaterial";
        try (Connection conn = connection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()){
                materials.add(studyMaterialFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving study materials", e);
        }
        return materials;
    }

    @Override
    public boolean insertStudyMaterial(StudyMaterial material) {
        String sql = "INSERT INTO studyMaterial (materialId, owner, title, materialType) VALUES (?, ?, ?, ?)";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, material.getID());
            pst.setString(2, material.getOwner());
            pst.setString(3, material.getTitle());
            pst.setInt(4, material.getType());
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            throw new PersistenceException("Error inserting study material", e);
        }
    }

    @Override
    public boolean updateStudyMaterial(StudyMaterial material) {
        String sql = "UPDATE studyMaterial SET owner = ?, title = ?, materialType = ? WHERE materialId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, material.getOwner());
            pst.setString(2, material.getTitle());
            pst.setInt(3, material.getType());
            pst.setString(4, material.getID());
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            throw new PersistenceException("Error updating study material with ID: " + material.getID(), e);
        }
    }

    @Override
    public boolean deleteStudyMaterial(StudyMaterial material) {
        String sql = "DELETE FROM studyMaterial WHERE materialId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, material.getID());
            int affected = pst.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            throw new PersistenceException("Error deleting study material with ID: " + material.getID(), e);
        }
    }

    /**
     * Retrieves a StudyMaterial by its unique ID.
     *
     * @param materialId the unique identifier of the study material (as a String)
     * @return the corresponding StudyMaterial object, or null if not found.
     */
    @Override
    public StudyMaterial getStudyMaterialById(String materialId) {
        StudyMaterial material = null;
        String sql = "SELECT * FROM studyMaterial WHERE materialId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, materialId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    material = studyMaterialFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving study material by ID: " + materialId, e);
        }
        return material;
    }

    @Override
    public ArrayList<Tag> getTagsByMaterialId(String materialId) {
        ArrayList<Tag> tags = new ArrayList<>();
        String sql = "SELECT * FROM materialTags WHERE materialId = ?";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, materialId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    int tagId = rs.getInt("tagId");
                    String matId = rs.getString("materialId");
                    String tagText = rs.getString("tag");
                    tags.add(new Tag(tagId, matId, tagText));
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving tags for materialId: " + materialId, e);
        }
        return tags;
    }

}
