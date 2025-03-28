package comp3350.examit.utilities;

import comp3350.examit.application.Services;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.UserPersistence;

/**
 * Centralized manager for handling user XP operations
 */
public class UserXPManager {
    
    /**
     * Awards XP to the current user for creating a study material and updates the database
     * @param studyMaterial The study material that was created
     * @return true if the XP was successfully awarded and saved, false otherwise
     */
    public static boolean awardXPForCreatingMaterial(StudyMaterial studyMaterial) {
        User currentUser = Services.getCurrentUser();
        if (currentUser == null || studyMaterial == null) {
            return false;
        }
        
        // Award XP based on the study material type
        currentUser.addStudyMaterial(studyMaterial);
        
        // Update the XP in the database
        UserPersistence userPersistence = Services.getUserPersistence();
        return userPersistence.updateUserXPData(currentUser);
    }
} 