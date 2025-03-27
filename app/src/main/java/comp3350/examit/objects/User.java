package comp3350.examit.objects;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {
    private String userId;      // Unique identifier generated via UUID.
    private String username;
    private String email;
    private String password;    // Consider storing a hashed version.
    private List<StudyMaterial> studyMaterials;

    // Constructor for new users (auto-generates the ID)
    public User(String username, String email, String password) {
        this.userId = UUID.randomUUID().toString();
        this.username = username;
        this.email = email;
        this.password = password;
        this.studyMaterials = new ArrayList<>();
    }

    // Constructor for existing users (ID provided)
    public User(String userId, String username, String email, String password) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.password = password;
        this.studyMaterials = new ArrayList<>();
    }

    // Getters and setters
    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public List<StudyMaterial> getStudyMaterials() {
        return studyMaterials;
    }

    // Add a study material to the user's collection
    public void addStudyMaterial(StudyMaterial material) {
        if (material != null) {
            studyMaterials.add(material);
        }
    }

    // Remove a study material from the user's collection
    public boolean removeStudyMaterial(StudyMaterial material) {
        return studyMaterials.remove(material);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
