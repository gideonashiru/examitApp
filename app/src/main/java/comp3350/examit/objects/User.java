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
    
    // XP system fields
    protected int experiencePoints;
    protected int level;
    protected int flashcardsCreated;
    protected int testsCompleted;
    protected int studyGuidesCreated;

    public User(String username, String email, String password) {
        this.userId = UUID.randomUUID().toString(); // Generates unique ID
        this.username = username;
        this.email = email;
        this.password = password;
        this.studyMaterials = new ArrayList<>();      // Initialize the studyMaterials list
        
        // Initialize XP system
        this.experiencePoints = 0;
        this.level = 1;
        this.flashcardsCreated = 0;
        this.testsCompleted = 0;
        this.studyGuidesCreated = 0;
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
        if (experiencePoints >= xpRequiredForNextLevel) {
            experiencePoints -= xpRequiredForNextLevel;
            level++;
        }
    }
    
    // Stats tracking methods
    public void incrementFlashcardsCreated() {
        flashcardsCreated++;
        addExperiencePoints(5); // 5 XP per flashcard
    }
    
    public void incrementTestsCompleted() {
        testsCompleted++;
        addExperiencePoints(20); // 20 XP per test
    }
    
    public void incrementStudyGuidesCreated() {
        studyGuidesCreated++;
        addExperiencePoints(15); // 15 XP per study guide
    }
    
    public int getFlashcardsCreated() {
        return flashcardsCreated;
    }
    
    public int getTestsCompleted() {
        return testsCompleted;
    }
    
    public int getStudyGuidesCreated() {
        return studyGuidesCreated;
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
}
