package comp3350.examit.persistence;

import java.util.List;

import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.User;

// Interface for Users Database
public interface UserPersistence {
    boolean addUser(User user);
    User getUserByEmail(String email);
    boolean checkUserExists(String email);
    boolean checkUsernameExists(String username);
    public List<StudyMaterial> getStudyMaterialsForUser(String userId);
    
    // Method to update user XP data in the database
    boolean updateUserXPData(User user);
}
