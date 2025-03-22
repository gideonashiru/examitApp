package comp3350.examit.objects;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class User {
    protected String userId;      // Auto-generated for every user
    protected String username;
    protected String email;
    protected String password;

    // New field: a list to store the study materials that the user owns
    protected List<StudyMaterial> studyMaterials;
    // a list to store studyMaterials

    public User(String username, String email, String password) {
        this.userId = UUID.randomUUID().toString(); // Generates unique ID
        this.username = username;
        this.email = email;
        this.password = password;
        this.studyMaterials = new ArrayList<>();      // Initialize the studyMaterials list
    }
    public User(String uID, String username, String email, String password) {
        this.userId = uID; // Generates unique ID
        this.username = username;
        this.email = email;
        this.password = password;
        this.studyMaterials = new ArrayList<>();      // Initialize the studyMaterials list
    }

    // Getters
    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    // Getter for the study materials list
    public List<StudyMaterial> getStudyMaterials() {
        return studyMaterials;
    }

    // Adds a StudyMaterial to the user's collection
    public void addStudyMaterial(StudyMaterial material) {
        if (material != null) {
            studyMaterials.add(material);
        }
    }

    // Optionally, you can add a method to remove a StudyMaterial
    public boolean removeStudyMaterial(StudyMaterial material) {
        return studyMaterials.remove(material);
    }

    // Abstract method: subclasses must define their user type
    public abstract String getUserType();

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
