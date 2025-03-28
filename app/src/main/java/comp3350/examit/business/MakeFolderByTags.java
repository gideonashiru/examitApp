package comp3350.examit.business;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.Folder;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Tag;
import comp3350.examit.objects.User;

public class MakeFolderByTags {

    private final Folder ListOffolder;
    // This value stores the study material created by the user.
    private List<StudyMaterial> UserStudyMaterial;
    private UserStudyMaterialTotalTags tagsfilter;
    private User user;

    public MakeFolderByTags(User currentUser) {
        ListOffolder = new Folder();
        tagsfilter = new UserStudyMaterialTotalTags(currentUser);
        user = currentUser;
        UserStudyMaterial = user.getStudyMaterials();
    }

    // Create folders using the unique Tag objects from UserStudyMaterialTotalTags.
    public void MakeFolders() {
        // Call the method with the correct case (tagsInDB() not TagsInDB())
        ArrayList<Tag> tagObjList = tagsfilter.tagsInDB();
        for (int i = 0; i < tagObjList.size(); i++) {
            // Extract the tag text from the Tag object.
            String folderName = tagObjList.get(i).getTag();
            ListOffolder.createfolder(folderName);
        }
    }

    // Assign each StudyMaterial to the appropriate folder based on its tags.
    public void inputFoldersStudyMaterial() {
        // Iterate through each folder.
        for (int i = 0; i < ListOffolder.returnfoldersLength(); i++) {
            String currentFolderTag = ListOffolder.returnfolderName(i);
            // Iterate through the user's study materials.
            for (int j = 0; j < UserStudyMaterial.size(); j++) {
                StudyMaterial currentStudyMaterial = UserStudyMaterial.get(j);
                ArrayList<Tag> currentStudyMaterialTags = currentStudyMaterial.getTags();
                // Check if any Tag in currentStudyMaterial has a text equal to currentFolderTag.
                for (Tag t : currentStudyMaterialTags) {
                    if (t.getTag().equals(currentFolderTag)) {
                        ListOffolder.FavourtingStudyMaterial(currentFolderTag, currentStudyMaterial);
                        break; // Move on after finding a match.
                    }
                }
            }
        }
    }

    public Folder returnFolderList() {
        return ListOffolder;
    }
}
