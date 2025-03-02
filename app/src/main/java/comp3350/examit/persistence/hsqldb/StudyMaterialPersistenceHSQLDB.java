package comp3350.examit.persistence.hsqldb;

import java.sql.*;
import java.util.ArrayList;

import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.FlashCard;
import comp3350.examit.objects.StudyGuide;
//import comp3350.examit.objects.MockTest;
import comp3350.examit.persistence.StudyMaterialPersistence;

public class StudyMaterialPersistenceHSQLDB implements StudyMaterialPersistence {

    private final String dbPath;

    public StudyMaterialPersistenceHSQLDB(final String dbPath) {
        this.dbPath = dbPath;
    }

    // Establish a connection to HSQLDB.
    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    // Create a StudyMaterial object from a ResultSet row.
    private StudyMaterial studyMaterialFromResultSet(final ResultSet rs) throws SQLException {
        int materialId = rs.getInt("materialId");
        String owner = rs.getString("owner");
        int materialType = rs.getInt("materialType");
        // We convert the auto-generated materialId (int) to a String to match the constructor.
        return new StudyMaterial(String.valueOf(materialId), owner, materialType);
    }

    @Override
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
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);
            // First, insert into the common studyMaterial table.
            String sqlCommon = "INSERT INTO studyMaterial (owner, materialType) VALUES (?, ?)";
            int generatedMaterialId = 0;
            try (PreparedStatement pstCommon = conn.prepareStatement(sqlCommon, Statement.RETURN_GENERATED_KEYS)) {
                pstCommon.setString(1, material.getOwner());
                pstCommon.setInt(2, material.getType());
                int affectedRows = pstCommon.executeUpdate();
                if (affectedRows == 0) {
                    conn.rollback();
                    return false;
                }
                try (ResultSet generatedKeys = pstCommon.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        generatedMaterialId = generatedKeys.getInt(1);
                    } else {
                        conn.rollback();
                        return false;
                    }
                }
            }
            // Now insert into the subclass table based on materialType.
            if(material.getType() == 1) {  // Flashcard
                String sqlFlash = "INSERT INTO flashcards (materialId, question, answer) VALUES (?, ?, ?)";
                try (PreparedStatement pstFlash = conn.prepareStatement(sqlFlash)) {
                    String question = "";
                    String answer = "";
                    if(material instanceof FlashCard) {
                        FlashCard fc = (FlashCard) material;
                        question = fc.getQuestion();
                        answer = fc.getAnswer();
                    }
                    pstFlash.setInt(1, generatedMaterialId);
                    pstFlash.setString(2, question);
                    pstFlash.setString(3, answer);
                    if (pstFlash.executeUpdate() == 0) {
                        conn.rollback();
                        return false;
                    }
                }
            } else if(material.getType() == 2) {  // StudyGuide
                String sqlGuide = "INSERT INTO studyGuides (materialId, title, content) VALUES (?, ?, ?)";
                try (PreparedStatement pstGuide = conn.prepareStatement(sqlGuide)) {
                    String title = "";
                    String content = "";
                    if(material instanceof StudyGuide) {
                        StudyGuide sg = (StudyGuide) material;
                        title = sg.getTitle();
                        content = sg.getContent();
                    }
                    pstGuide.setInt(1, generatedMaterialId);
                    pstGuide.setString(2, title);
                    pstGuide.setString(3, content);
                    if (pstGuide.executeUpdate() == 0) {
                        conn.rollback();
                        return false;
                    }
                }
            } else if(material.getType() == 3) {  // MockTest
                String sqlTest = "INSERT INTO mockTests (materialId, testTitle) VALUES (?, ?)";
                try (PreparedStatement pstTest = conn.prepareStatement(sqlTest)) {
                    String testTitle = "";
                    if(material instanceof MockTest) {
                       // MockTest mt = (MockTest) material;
                       // testTitle = mt.getTestTitle();
                    }
                    pstTest.setInt(1, generatedMaterialId);
                    pstTest.setString(2, testTitle);
                    if (pstTest.executeUpdate() == 0) {
                        conn.rollback();
                        return false;
                    }
                }
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return false;
        } finally {
            try { if (conn != null) conn.setAutoCommit(true); conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    public boolean updateStudyMaterial(StudyMaterial material) {
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);
            // Update common studyMaterial row.
            String sqlCommon = "UPDATE studyMaterial SET owner = ?, materialType = ? WHERE materialId = ?";
            int materialId = Integer.parseInt(material.getID());
            try (PreparedStatement pstCommon = conn.prepareStatement(sqlCommon)) {
                pstCommon.setString(1, material.getOwner());
                pstCommon.setInt(2, material.getType());
                pstCommon.setInt(3, materialId);
                if (pstCommon.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                }
            }
            // Update the subclass table based on materialType.
            if(material.getType() == 1) {  // Flashcard
                String sqlFlash = "UPDATE flashcards SET question = ?, answer = ? WHERE materialId = ?";
                try (PreparedStatement pstFlash = conn.prepareStatement(sqlFlash)) {
                    String question = "";
                    String answer = "";
                    if(material instanceof FlashCard) {
                        FlashCard fc = (FlashCard) material;
                        question = fc.getQuestion();
                        answer = fc.getAnswer();
                    }
                    pstFlash.setString(1, question);
                    pstFlash.setString(2, answer);
                    pstFlash.setInt(3, materialId);
                    if (pstFlash.executeUpdate() == 0) {
                        conn.rollback();
                        return false;
                    }
                }
            } else if(material.getType() == 2) {  // StudyGuide
                String sqlGuide = "UPDATE studyGuides SET title = ?, content = ? WHERE materialId = ?";
                try (PreparedStatement pstGuide = conn.prepareStatement(sqlGuide)) {
                    String title = "";
                    String content = "";
                    if(material instanceof StudyGuide) {
                        StudyGuide sg = (StudyGuide) material;
                        title = sg.getTitle();
                        content = sg.getContent();
                    }
                    pstGuide.setString(1, title);
                    pstGuide.setString(2, content);
                    pstGuide.setInt(3, materialId);
                    if (pstGuide.executeUpdate() == 0) {
                        conn.rollback();
                        return false;
                    }
                }
            } else if(material.getType() == 3) {  // MockTest
                String sqlTest = "UPDATE mockTests SET testTitle = ? WHERE materialId = ?";
                try (PreparedStatement pstTest = conn.prepareStatement(sqlTest)) {
                    String testTitle = "";
                    if(material instanceof MockTest) {
                        MockTest mt = (MockTest) material;
                        testTitle = mt.getTestTitle();
                    }
                    pstTest.setString(1, testTitle);
                    pstTest.setInt(2, materialId);
                    if (pstTest.executeUpdate() == 0) {
                        conn.rollback();
                        return false;
                    }
                }
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return false;
        } finally {
            try { if (conn != null) conn.setAutoCommit(true); conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    @Override
    public boolean deleteStudyMaterial(StudyMaterial material) {
        Connection conn = null;
        try {
            conn = connection();
            conn.setAutoCommit(false);
            int materialId = Integer.parseInt(material.getID());
            // Delete from subclass table first based on material type.
            if(material.getType() == 1) {
                String sqlFlash = "DELETE FROM flashcards WHERE materialId = ?";
                try (PreparedStatement pstFlash = conn.prepareStatement(sqlFlash)) {
                    pstFlash.setInt(1, materialId);
                    pstFlash.executeUpdate();
                }
            } else if(material.getType() == 2) {
                String sqlGuide = "DELETE FROM studyGuides WHERE materialId = ?";
                try (PreparedStatement pstGuide = conn.prepareStatement(sqlGuide)) {
                    pstGuide.setInt(1, materialId);
                    pstGuide.executeUpdate();
                }
            } else if(material.getType() == 3) {
                String sqlTest = "DELETE FROM mockTests WHERE materialId = ?";
                try (PreparedStatement pstTest = conn.prepareStatement(sqlTest)) {
                    pstTest.setInt(1, materialId);
                    pstTest.executeUpdate();
                }
            }
            // Finally, delete from the common studyMaterial table.
            String sqlCommon = "DELETE FROM studyMaterial WHERE materialId = ?";
            try (PreparedStatement pstCommon = conn.prepareStatement(sqlCommon)) {
                pstCommon.setInt(1, materialId);
                if (pstCommon.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                }
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return false;
        } finally {
            try { if (conn != null) conn.setAutoCommit(true); conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}
