package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import comp3350.examit.application.Services;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.TagPersistence;

public class StudyGuidePersistenceHSQLDB implements StudyGuidePersistence {

    private final String dbPath;

    public StudyGuidePersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    // Retrieves a connection to the HSQLDB database.
    private Connection connection() {
        try {
            return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
        } catch (SQLException e) {
            throw new PersistenceException("Error connecting to database", e);
        }
    }

    @Override
    public StudyGuide getStudyGuideById(String materialId) {
        StudyGuide guide = null;
        String sql = "SELECT sg.guideId, sg.materialId, sg.title, sg.content, sm.owner " +
                "FROM studyGuides sg " +
                "JOIN studyMaterial sm ON sg.materialId = sm.materialId " +
                "WHERE sg.materialId = ? AND sm.materialType = 2";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, materialId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String title = rs.getString("title");
                    String content = rs.getString("content");
                    String owner = rs.getString("owner");
                    // Assume the StudyGuide constructor: StudyGuide(String id, String owner, String title, String content)
                    guide = new StudyGuide(materialId, owner, title, content);
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving StudyGuide by materialId: " + materialId, e);
        }
        return guide;
    }

    @Override
    public List<StudyGuide> getAllStudyGuides() {
        List<StudyGuide> guides = new ArrayList<>();
        String sql = "SELECT sg.guideId, sg.materialId, sg.title, sg.content, sm.owner " +
                "FROM studyGuides sg " +
                "JOIN studyMaterial sm ON sg.materialId = sm.materialId " +
                "WHERE sm.materialType = 2";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                String materialId = rs.getString("materialId");
                String title = rs.getString("title");
                String content = rs.getString("content");
                String owner = rs.getString("owner");
                StudyGuide guide = new StudyGuide(materialId, owner, title, content);
                guides.add(guide);
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving all StudyGuides", e);
        }
        return guides;
    }



    @Override
    public StudyGuide insertStudyGuide(StudyGuide guide) {
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);

            // Step 1: Insert into studyMaterial table.
            // materialType = 2 indicates a StudyGuide.
            String sqlMaterial = "INSERT INTO studyMaterial (materialId, owner, title, materialType) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstMat = conn.prepareStatement(sqlMaterial)) {
                pstMat.setString(1, guide.getID());
                pstMat.setString(2, guide.getOwner());
                pstMat.setString(3, guide.getTitle());
                pstMat.setInt(4, 2);
                int affected = pstMat.executeUpdate();
                if (affected == 0) {
                    conn.rollback();
                    throw new PersistenceException("Failed to insert study material for StudyGuide", null);
                }
            }

            //INSERT TAG INTO STUDY MATERIALS
            TagPersistence tagDB = Services.getTagPersistence();
            for(Tag tag : guide.getTags()) {
                tagDB.insertTag(tag);
            }

            // Step 2: Insert into studyGuides table.
            String sqlGuide = "INSERT INTO studyGuides (materialId, title, content) VALUES (?, ?, ?)";
            try (PreparedStatement pstGuide = conn.prepareStatement(sqlGuide)) {
                pstGuide.setString(1, guide.getID());
                pstGuide.setString(2, guide.getTitle());
                pstGuide.setString(3, guide.getContent());
                int affectedRows = pstGuide.executeUpdate();
                if (affectedRows == 0) {
                    conn.rollback();
                    throw new PersistenceException("Failed to insert StudyGuide details", null);
                }
            }
            conn.commit();
            return guide;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    throw new PersistenceException("Error rolling back transaction", ex);
                }
            }
            throw new PersistenceException("Error inserting StudyGuide", e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    throw new PersistenceException("Error closing connection", e);
                }
            }
        }
    }

    @Override
    public StudyGuide updateStudyGuide(StudyGuide oldGuide, StudyGuide newGuide) {
        String materialId = oldGuide.getID();
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);

            String sql = "UPDATE studyGuides SET title = ?, content = ? WHERE materialId = ?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, newGuide.getTitle());
                pst.setString(2, newGuide.getContent());
                pst.setString(3, materialId);
                int affected = pst.executeUpdate();
                if (affected == 0) {
                    conn.rollback();
                    throw new PersistenceException("No rows updated for StudyGuide with ID: " + materialId, null);
                }
            }
            conn.commit();
            oldGuide.setTitle(newGuide.getTitle());
            oldGuide.setContent(newGuide.getContent());
            return oldGuide;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    throw new PersistenceException("Error rolling back transaction", ex);
                }
            }
            throw new PersistenceException("Error updating StudyGuide with ID: " + materialId, e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    throw new PersistenceException("Error closing connection", e);
                }
            }
        }
    }



    @Override
    public void deleteStudyGuide(StudyGuide guide) {
        String materialId = guide.getID();
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);
            String sql = "DELETE FROM studyMaterial WHERE materialId = ? AND materialType = 2";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, materialId);
                pst.executeUpdate();
            }
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    throw new PersistenceException("Error rolling back transaction", ex);
                }
            }
            throw new PersistenceException("Error deleting StudyGuide with ID: " + materialId, e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    throw new PersistenceException("Error closing connection", e);
                }
            }
        }
    }

    @Override
    public StudyGuide getStudyGuideByUserId(String owner) {
        StudyGuide guide = null;
        String sql = "SELECT sg.guideId, sg.materialId, sg.title, sg.content, sm.owner " +
                "FROM studyGuides sg " +
                "JOIN studyMaterial sm ON sg.materialId = sm.materialId " +
                "WHERE sm.owner = ? AND sm.materialType = 2";
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, owner);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String materialId = rs.getString("materialId");
                    String title = rs.getString("title");
                    String content = rs.getString("content");
                    // Here, 'sm.owner' is already joined from the users table (or stored as the owner id).
                    String ownerName = rs.getString("owner");
                    guide = new StudyGuide(materialId, ownerName, title, content);
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving StudyGuide by owner: " + owner, e);
        }
        return guide;
    }

}
