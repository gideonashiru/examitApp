package comp3350.examit.business;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Tag;
import comp3350.examit.objects.User;

public class UserStudyMaterialTotalTags {
    private ArrayList<Tag> tagsList;  // Changed to store Tag objects
    private List<StudyMaterial> userStudyMaterial;
    private User user;

    public UserStudyMaterialTotalTags(User currentUser) {
        tagsList = new ArrayList<>();
        user = currentUser;
        userStudyMaterial = user.getStudyMaterials();
    }

    /**
     * Gets the unique Tag objects that appear in the study materials
     * created by the user. Useful for creating "folders" or categories.
     */
    public ArrayList<Tag> tagsInDB() {
        if (userStudyMaterial == null || userStudyMaterial.isEmpty()) {
            System.out.println("No study materials found for user.");
            return null;
        }

        for (StudyMaterial currentSM : userStudyMaterial) {
            ArrayList<Tag> currentSMTags = currentSM.getTags();  // Now returns ArrayList<Tag>

            for (Tag tagObj : currentSMTags) {
                // Only add the tag if it's not already in our list
                if (!tagsList.contains(tagObj)) {
                    tagsList.add(tagObj);
                }
            }
        }
        return tagsList;
    }
}
