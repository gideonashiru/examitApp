//studyMaterial create by a user , and get a lsit of tags of its
package comp3350.examit.business;
import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.User;

public class UserStudyMaterialTotalTags {
    private ArrayList<String> TagsList ;

    private List<StudyMaterial> UserStudyMaterial;
    private User user;


    public UserStudyMaterialTotalTags(User Currentuser) {
        TagsList = new ArrayList<String>();
        user = Currentuser;
        UserStudyMaterial = user.getStudyMaterials();

    }



    //get the tags(unique) that shows up in the study material that the owner create
    //help in creating the folder
    public ArrayList<String> TagsInDB (){
        if(!UserStudyMaterial.isEmpty()|| UserStudyMaterial!=null){
            for(int i=0;i<UserStudyMaterial.size();i++){
                StudyMaterial currentSM = UserStudyMaterial.get(i);
                ArrayList<String>  currentSMTags = currentSM.getTags();
                for(int j=0;j<currentSMTags.size();j++){
                    //if new tags and the tags is created by the user
                    if(!TagsList.contains(currentSMTags.get(j))){
                        TagsList.add(currentSMTags.get(j));
                    }
                }

            }
            return TagsList;
        }
        else{
            System.out.println("no dataBase insert");
            return null;
        }

    }
}
