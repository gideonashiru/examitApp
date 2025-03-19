package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import comp3350.examit.objects.StudyGuide;
import comp3350.examit.persistence.StudyGuidePersistence;

public class StudyGuidePersistenceHSQLDB implements StudyGuidePersistence {

    private final String dbPath;

    public StudyGuidePersistenceHSQLDB(String dbPath) {
        this.dbPath = dbPath;
    }

    // Retrieves a connection to the HSQLDB database.
    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    // Retrieves all StudyGuide records by joining studyGuides and studyMaterial.
    @Override
    public List<StudyGuide> getAllStudyGuides() {
        List<StudyGuide> guides = new ArrayList<>();
        String sql = "SELECT sg.guideId, sg.materialId, sg.title, sg.content, sm.owner " +
                "FROM studyGuides sg " +
                "JOIN studyMaterial sm ON sg.materialId = sm.materialId " +
                "WHERE sm.materialType = 2";  // 2 indicates a StudyGuide
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                // Retrieve the materialId as a String.
                String materialId = rs.getString("materialId");
                String title = rs.getString("title");
                String content = rs.getString("content");
                String owner = rs.getString("owner");

                // Create a StudyGuide using the constructor: (id, owner, title, content)
                StudyGuide guide = new StudyGuide(materialId, owner, title, content);
                guides.add(guide);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return guides;
    }

    // Inserts a new StudyGuide into the database.
    @Override
    public StudyGuide insertStudyGuide(StudyGuide guide) {
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);

            // Step 1: Insert into studyMaterial table.
            // materialType = 2 for StudyGuide. We now include materialId and title.
            String sqlMaterial = "INSERT INTO studyMaterial (materialId, owner, title, materialType) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstMat = conn.prepareStatement(sqlMaterial)) {
                pstMat.setString(1, guide.getID());
                pstMat.setString(2, guide.getOwner());
                pstMat.setString(3, guide.getTitle());
                pstMat.setInt(4, 2);
                int affected = pstMat.executeUpdate();
                if (affected == 0) {
                    conn.rollback();
                    return null;
                }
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
                    return null;
                }
            }
            conn.commit();
            return guide;
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null)
                    conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            return null;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // Updates an existing StudyGuide.
    @Override
    public StudyGuide updateStudyGuide(StudyGuide oldGuide, StudyGuide newGuide) {
        String materialId = oldGuide.getID();  // Use the ID as a string.
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);

            // Update studyGuides table.
            String sql = "UPDATE studyGuides SET title = ?, content = ? WHERE materialId = ?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, newGuide.getTitle());
                pst.setString(2, newGuide.getContent());
                pst.setString(3, materialId);
                int affected = pst.executeUpdate();
                if (affected == 0) {
                    conn.rollback();
                    return null;
                }
            }
            conn.commit();
            // Update oldGuide's fields.
            oldGuide.setTitle(newGuide.getTitle());
            oldGuide.setContent(newGuide.getContent());
            return oldGuide;
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null)
                    conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            return null;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // Deletes a StudyGuide from the database.
    // We delete from studyMaterial; ON DELETE CASCADE will remove the related studyGuides.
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
            e.printStackTrace();
            try {
                if (conn != null)
                    conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
