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
    // XP system fields
    protected int experiencePoints;
    protected int level;
    protected double rating;    // User rating (0.0 - 5.0)

    // Constructor for new users (auto-generates the ID)
    public User(String username, String email, String password) {
        this.userId = UUID.randomUUID().toString();
        this.username = username;
        this.email = email;
        this.password = password;
        this.studyMaterials = new ArrayList<>();
        this.experiencePoints = 0;
        this.level = 1;
        this.rating = 0.0;
    }

    // Constructor for existing users (ID provided)
    public User(String userId, String username, String email, String password) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.password = password;
        this.studyMaterials = new ArrayList<>();
        this.experiencePoints = 0;
        this.level = 1;
        this.rating = 0.0;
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
            // Award XP for creating study material
            addExperiencePoints(getXpRewardForStudyMaterial(material));
        }
    }

    // Get XP reward based on study material type
    private int getXpRewardForStudyMaterial(StudyMaterial material) {
        switch(material.getType()) {
            case 1: // Flashcard
                return 5;
            case 2: // Study guide
                return 15;
            case 3: // Mock test
                return 20;
            default:
                return 0;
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

    // XP System methods
    public int getExperiencePoints() {
        return experiencePoints;
    }

    public void addExperiencePoints(int points) {
        this.experiencePoints += points;
        checkLevelUp();
    }

    public int getLevel() {
        return level;
    }

    private void checkLevelUp() {
        // Simple leveling formula: level up at 100 * current level XP
        int xpRequiredForNextLevel = 100 * level;
        while (experiencePoints >= xpRequiredForNextLevel) {
            experiencePoints -= xpRequiredForNextLevel;
            level++;
            // Recalculate XP required for next level after leveling up
            xpRequiredForNextLevel = 100 * level;
        }
    }

    // Calculate XP needed for next level
    public int getXpForNextLevel() {
        return 100 * level;
    }

    // Calculate XP progress as a percentage
    public int getXpProgressPercent() {
        int xpNeeded = getXpForNextLevel();
        return (experiencePoints * 100) / xpNeeded;
    }

    // Rating getter and setter
    public double getRating() {
        return rating;
    }
    
    public void setRating(double rating) {
        // Ensure rating is between 0 and 5
        if (rating < 0) {
            this.rating = 0.0;
        } else if (rating > 5.0) {
            this.rating = 5.0;
        } else {
            this.rating = rating;
        }
    }

    public void setExperiencePointsDirect(int points) {
        this.experiencePoints = points;
        checkLevelUp();  // Still check level after setting
    }
}
