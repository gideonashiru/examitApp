package comp3350.examit.business;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.Folder;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.User;

public class MakeFolderByTags {

    private final Folder ListOffolder;
    //this value store the data from study material db , it will change after we implement the database
    private List<StudyMaterial> UserStudyMaterial;
    private UserStudyMaterialTotalTags tagsfilter;
    private User user;

    public MakeFolderByTags( User currentUser) {
        ListOffolder = new Folder();
        tagsfilter = new UserStudyMaterialTotalTags(currentUser);
        user = currentUser;
        UserStudyMaterial = user.getStudyMaterials();
    }
    // make folder by the tags list we got from UserStudyMaterialTotalTags
    public void MakeFolders(){
        ArrayList<String> ListOfTags = tagsfilter.TagsInDB();
        for(int i=0;i< ListOfTags.size();i++){
            ListOffolder.createfolder(ListOfTags.get(i));
        }
    }
    //get the SID of the study material that the user create into different tag folders
    public void inputFoldersStudyMaterial(){
        //currently all the folders are empty
        for(int i=0;i< ListOffolder.returnfoldersLength();i++){
           String currentFolderTag = ListOffolder.returnfolderName(i);
           //go to the the study material user had create , add the Study material SID one by one into these folders
            for(int j=0;j<UserStudyMaterial.size();j++){
                StudyMaterial currentStudyMaterial = UserStudyMaterial.get(j);
                ArrayList<String> currentStudyMaterialTags = currentStudyMaterial.getTags();
                if(currentStudyMaterialTags.contains(currentFolderTag)){
                    ListOffolder.FavourtingStudyMaterial(currentFolderTag,currentStudyMaterial.getID());
                }
            }
        }
    }
    public Folder returnFolderList(){
        return ListOffolder;
    }

}
