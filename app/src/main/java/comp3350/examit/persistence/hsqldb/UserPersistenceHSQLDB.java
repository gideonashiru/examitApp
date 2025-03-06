package comp3350.examit.persistence.hsqldb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.User;
import comp3350.examit.objects.Student;
import comp3350.examit.objects.Teacher;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.persistence.UserPersistence;

public class UserPersistenceHSQLDB implements UserPersistence {

    private final String dbPath;

    public UserPersistenceHSQLDB(final String dbPath) {
        this.dbPath = dbPath;
    }

    // Establish a connection to the HSQLDB database
    private Connection connection() throws SQLException {
        return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
    }

    // Convert a ResultSet row into a User object
    private User fromResultSet(final ResultSet rs) throws SQLException {
        String userId = rs.getString("userId");
        String username = rs.getString("username");
        String email = rs.getString("email");
        String passwordHash = rs.getString("passwordHash");
        String userType = rs.getString("userType");

        if ("Teacher".equals(userType)) {
            // Create a Teacher object. (Assumes your Teacher class uses the constructor that accepts username, email, and password.)
            return new Teacher(username, email, passwordHash);
        } else if ("Student".equals(userType)) {
            return new Student(username, email, passwordHash);
        }
        return null;
    }

    @Override
    public boolean addUser(User user) {
        try (final Connection conn = connection()) {
            // Insert into the users table
            String sqlUser = "INSERT INTO users (userId, username, email, passwordHash, userType) VALUES (?, ?, ?, ?, ?)";
            System.out.println("Here it is");
            try (PreparedStatement pst = conn.prepareStatement(sqlUser)) {
                pst.setString(1, user.getUserId()); // The user should have a UUID already generated in its constructor
                pst.setString(2, user.getUsername());
                pst.setString(3, user.getEmail());
                pst.setString(4, user.getPassword());
                pst.setString(5, user.getUserType());

                int affectedRows = pst.executeUpdate();
                if (affectedRows == 0) {
                    return false;
                }
            }
            // If the user is a teacher, also insert into the teachers table
            if ("Teacher".equals(user.getUserType())) {
                String sqlTeacher = "INSERT INTO teachers (userId) VALUES (?)";
                try (PreparedStatement pstTeacher = conn.prepareStatement(sqlTeacher)) {
                    pstTeacher.setString(1, user.getUserId());
                    int affectedRows = pstTeacher.executeUpdate();
                    if (affectedRows == 0) {
                        return false;
                    }
                }
            }
            if ("Student".equals(user.getUserType())) {
                String sqlStudent = "INSERT INTO students (userId) VALUES (?)";
                try (PreparedStatement pstStudent = conn.prepareStatement(sqlStudent)) {
                    pstStudent.setString(1, user.getUserId());
                    int affectedRows = pstStudent.executeUpdate();
                    if (affectedRows == 0) {
                        return false;
                    }
                }
            }

            return true;
        } catch (final SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public User getUserByEmail(String userId) {
        try (final Connection conn = connection();
             final PreparedStatement pst = conn.prepareStatement("SELECT * FROM users WHERE email = ?")) {
            System.out.println("Here it is");
            pst.setString(1, userId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return fromResultSet(rs);
                }
            }
            return null;
        } catch (final SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean checkUserExists(String email) {
        return getUserByEmail(email) != null;
    }

    @Override
    public boolean checkUsernameExists(String username) {
        try (final Connection conn = connection();
             final PreparedStatement pst = conn.prepareStatement("SELECT COUNT(*) FROM users WHERE username = ?")) {

            pst.setString(1, username);
            try (ResultSet rs = pst.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (final SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves a list of StudyMaterial objects owned by a given user.
     *
     * @param userId the unique identifier of the user (UUID as String)
     * @return a list of StudyMaterial objects
     */
    public List<StudyMaterial> getStudyMaterialsForUser(String userId) {
        List<StudyMaterial> materials = new ArrayList<>();
        try (final Connection conn = connection();
             final PreparedStatement pst = conn.prepareStatement("SELECT * FROM studyMaterial WHERE owner = ?")) {

            pst.setString(1, userId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    StudyMaterial material = studyMaterialFromResultSet(rs);
                    materials.add(material);
                }
            }
        } catch (final SQLException e) {
            e.printStackTrace();
        }
        return materials;
    }

    // Converts a ResultSet row into a StudyMaterial object
    private StudyMaterial studyMaterialFromResultSet(final ResultSet rs) throws SQLException {
        int materialId = rs.getInt("materialId");
        String owner = rs.getString("owner");
        int materialType = rs.getInt("materialType");
        String title = rs.getString("title");

        // Convert materialId to String using String.valueOf(...)
        return new StudyMaterial(String.valueOf(materialId), owner, title, materialType);
    }
}
