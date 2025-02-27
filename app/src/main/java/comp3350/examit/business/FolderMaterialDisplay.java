//folder material display
package comp3350.examit.business;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import comp3350.examit.objects.Folder;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.User;
import comp3350.srsys.*;
public class FolderMaterialDisplay {


        private final Folder ListOffolders;
        //this value store the data from study material db , it will change after we implement the database
        private List<StudyMaterial> UserStudyMaterial;
        private User user;
        public FolderMaterialDisplay(Folder ListOffolders, User currentUser) {
            this.ListOffolders = ListOffolders;
            user = currentUser;
            setStudyMaterialDataBase(user.getStudyMaterials());
        }


    //function
        //set DB
        private void setStudyMaterialDataBase(List<StudyMaterial>  SMuserCreate){
            UserStudyMaterial = SMuserCreate;
        }

        public List<StudyMaterial> returnStudyMaterialsInFolder(String folderName){
            List<String> ListOfSID = ListOffolders.returnfolderStudyMaterials(folderName);
            List<StudyMaterial> returnList = new ArrayList<StudyMaterial>();
            if(ListOfSID != null ){
                    for (int i = 0; i < UserStudyMaterial.size(); i++) {
                        StudyMaterial currentSM = UserStudyMaterial.get(i);
                        if(ListOfSID.contains(currentSM.getID())){
                            returnList.add(currentSM);
                        }
                    }
                return returnList;
            }
            else{
                System.out.println("file not exist");
                return null;
            }

        }

}
