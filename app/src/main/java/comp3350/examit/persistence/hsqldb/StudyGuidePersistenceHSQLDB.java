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

    // Returns a connection to the HSQLDB database.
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
                int intMaterialId = rs.getInt("materialId");
                int guideId = rs.getInt("guideId");
                String title = rs.getString("title");
                String content = rs.getString("content");
                String owner = rs.getString("owner");

                // Create a StudyGuide using an overloaded constructor.
                // Assume the constructor takes (owner, title, content)
                StudyGuide guide = new StudyGuide(owner, title, content);
                // Set the SID (as String) from the intMaterialId.
                guide.setID(String.valueOf(intMaterialId));
                guide.setGuideId(guideId);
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

            // Step 1: Insert into studyMaterial (common fields)
            // materialType = 2 for StudyGuide
            String sqlMaterial = "INSERT INTO studyMaterial (owner, materialType) VALUES (?, ?)";
            try (PreparedStatement pstMat = conn.prepareStatement(sqlMaterial, Statement.RETURN_GENERATED_KEYS)) {
                pstMat.setString(1, guide.getOwner());
                pstMat.setInt(2, 2);
                int affected = pstMat.executeUpdate();
                if (affected == 0) {
                    conn.rollback();
                    return null;
                }
                int generatedIntID = 0;
                try (ResultSet rs = pstMat.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedIntID = rs.getInt(1);
                    } else {
                        conn.rollback();
                        return null;
                    }
                }

                // Step 2: Insert into studyGuides (specific fields)
                String sqlGuide = "INSERT INTO studyGuides (materialId, title, content) VALUES (?, ?, ?)";
                try (PreparedStatement pstGuide = conn.prepareStatement(sqlGuide, Statement.RETURN_GENERATED_KEYS)) {
                    pstGuide.setInt(1, generatedIntID);
                    pstGuide.setString(2, guide.getTitle());
                    pstGuide.setString(3, guide.getContent());
                    int affectedRows = pstGuide.executeUpdate();
                    if (affectedRows == 0) {
                        conn.rollback();
                        return null;
                    }
                    int generatedGuideId = 0;
                    try (ResultSet guideKeys = pstGuide.getGeneratedKeys()) {
                        if (guideKeys.next()) {
                            generatedGuideId = guideKeys.getInt(1);
                        }
                    }
                    conn.commit();
                    // Update the StudyGuide object with the generated IDs.
                    guide.setID(String.valueOf(generatedIntID));
                    guide.setGuideId(generatedGuideId);
                    return guide;
                }
            }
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
    // It uses the guide's SID (converted to int) to locate the record.
    @Override
    public StudyGuide updateStudyGuide(StudyGuide oldGuide, StudyGuide newGuide) {
        // Use the SID stored in oldGuide (as String) and convert it to int.
        int intMaterialId;
        try {
            intMaterialId = Integer.parseInt(oldGuide.getID());
        } catch (NumberFormatException e) {
            return null;
        }
        int guideId = oldGuide.getGuideId();
        if (guideId <= 0) {
            return null;
        }
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);

            // Update studyGuides table.
            String sql = "UPDATE studyGuides SET title = ?, content = ? WHERE guideId = ?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, newGuide.getTitle());
                pst.setString(2, newGuide.getContent());
                pst.setInt(3, guideId);
                int affected = pst.executeUpdate();
                if (affected == 0) {
                    conn.rollback();
                    return null;
                }
                conn.commit();
                // Update oldGuide's fields.
                oldGuide.setTitle(newGuide.getTitle());
                oldGuide.setContent(newGuide.getContent());
                return oldGuide;
            }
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
    // We delete from studyMaterial using the SID, which cascades to studyGuides.
    @Override
    public void deleteStudyGuide(StudyGuide guide) {
        int intMaterialId;
        try {
            intMaterialId = Integer.parseInt(guide.getID());
        } catch (NumberFormatException e) {
            return;
        }
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);
            // Delete from studyMaterial; ON DELETE CASCADE will remove the studyGuide row.
            String sql = "DELETE FROM studyMaterial WHERE materialId = ?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, intMaterialId);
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
