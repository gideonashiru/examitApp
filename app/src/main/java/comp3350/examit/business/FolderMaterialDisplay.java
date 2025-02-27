//folder material display
package comp3350.examit.business;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import comp3350.examit.objects.Folder;
import comp3350.examit.objects.StudyMaterial;
import comp3350.srsys.*;
public class FolderMaterialDisplay {


        private final Folder ListOffolders;
        //this value store the data from study material db , it will change after we implement the database
        private List<StudyMaterial> StudyMaterialDB;
        public FolderMaterialDisplay(Folder ListOffolders ,List<StudyMaterial> DB) {
            this.ListOffolders = ListOffolders;
            StudyMaterialDB = DB;
        }


    //function
        //set DB
        public void setStudyMaterialDataBase(List<StudyMaterial>  DB){
            this.StudyMaterialDB = DB;
        }

        public List<StudyMaterial> returnStudyMaterialInFolder(String folderName){
            List<String> ListOfSID = ListOffolders.returnfolderStudyMaterials(folderName);
            List<StudyMaterial> returnList = new ArrayList<StudyMaterial>();
            if(ListOfSID != null ){
                    for (int i = 0; i < StudyMaterialDB.size(); i++) {
                        StudyMaterial currentSM = StudyMaterialDB.get(i);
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
