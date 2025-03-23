package comp3350.examit.persistence.hsqldb;

import java.sql.*;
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

    // Establish a connection to the HSQLDB database.
    private Connection connection() {
        try {
            return DriverManager.getConnection("jdbc:hsqldb:file:" + dbPath + ";shutdown=true", "SA", "");
        } catch (SQLException e) {
            throw new PersistenceException("Error connecting to database", e);
        }
    }

    // Convert a ResultSet row into a User object.
    private User fromResultSet(final ResultSet rs) throws SQLException {
        String userId = rs.getString("userId");
        String username = rs.getString("username");
        String email = rs.getString("email");
        String passwordHash = rs.getString("passwordHash");
        String userType = rs.getString("userType");

        if ("Teacher".equals(userType)) {
            // Create a Teacher object. (Assumes your Teacher class uses the constructor that accepts username, email, and password.)
            return new Teacher(userId,username, email, passwordHash);
        } else if ("Student".equals(userType)) {
            return new Student(userId,username, email, passwordHash);
        }
        return null;
    }

    @Override
    public boolean addUser(User user) {
        try (Connection conn = connection()) {
            String sqlUser = "INSERT INTO users (userId, username, email, passwordHash, userType) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement pst = conn.prepareStatement(sqlUser)) {
                pst.setString(1, user.getUserId());
                pst.setString(2, user.getUsername());
                pst.setString(3, user.getEmail());
                pst.setString(4, user.getPassword());
                pst.setString(5, user.getUserType());

                int affectedRows = pst.executeUpdate();
                if (affectedRows == 0) {
                    throw new PersistenceException("No rows affected when adding user", null);
                }
            }
            if ("Teacher".equals(user.getUserType())) {
                String sqlTeacher = "INSERT INTO teachers (userId) VALUES (?)";
                try (PreparedStatement pstTeacher = conn.prepareStatement(sqlTeacher)) {
                    pstTeacher.setString(1, user.getUserId());
                    int affectedRows = pstTeacher.executeUpdate();
                    if (affectedRows == 0) {
                        throw new PersistenceException("No rows affected when adding teacher", null);
                    }
                }
            }
            if ("Student".equals(user.getUserType())) {
                String sqlStudent = "INSERT INTO students (userId) VALUES (?)";
                try (PreparedStatement pstStudent = conn.prepareStatement(sqlStudent)) {
                    pstStudent.setString(1, user.getUserId());
                    int affectedRows = pstStudent.executeUpdate();
                    if (affectedRows == 0) {
                        throw new PersistenceException("No rows affected when adding student", null);
                    }
                }
            }
            return true;
        } catch (SQLException e) {
            throw new PersistenceException("Error adding user", e);
        }
    }

    @Override
    public User getUserByEmail(String email) {
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement("SELECT * FROM users WHERE email = ?")) {
            pst.setString(1, email);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return fromResultSet(rs);
                }
            }
            return null;
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving user by email: " + email, e);
        }
    }

    @Override
    public boolean checkUserExists(String email) {
        return getUserByEmail(email) != null;
    }

    @Override
    public boolean checkUsernameExists(String username) {
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement("SELECT COUNT(*) FROM users WHERE username = ?")) {
            pst.setString(1, username);
            try (ResultSet rs = pst.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error checking if username exists: " + username, e);
        }
    }

    /**
     * Retrieves a list of StudyMaterial objects owned by a given user.
     *
     * @param userId the unique identifier of the user (UUID as String)
     * @return a list of StudyMaterial objects
     */
    @Override
    public List<StudyMaterial> getStudyMaterialsForUser(String userId) {
        List<StudyMaterial> materials = new ArrayList<>();
        try (Connection conn = connection();
             PreparedStatement pst = conn.prepareStatement("SELECT * FROM studyMaterial WHERE owner = ?")) {
            pst.setString(1, userId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    StudyMaterial material = studyMaterialFromResultSet(rs);
                    materials.add(material);
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Error retrieving study materials for user: " + userId, e);
        }
        return materials;
    }

    // Converts a ResultSet row into a StudyMaterial object.
    private StudyMaterial studyMaterialFromResultSet(final ResultSet rs) throws SQLException {
        String materialId = rs.getString("materialId");
        String owner = rs.getString("owner");
        int materialType = rs.getInt("materialType");
        String title = rs.getString("title");
        return new StudyMaterial(materialId, owner, title, materialType);
    }
}
