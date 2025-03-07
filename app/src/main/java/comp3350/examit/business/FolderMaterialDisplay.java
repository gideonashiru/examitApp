//folder material display
package comp3350.examit.business;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import comp3350.examit.objects.Folder;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.User;
public class FolderMaterialDisplay {


        private final Folder ListOffolders;
        //this value store the data from study material db , it will change after we implement the database
        private List<StudyMaterial> UserStudyMaterial;
        public FolderMaterialDisplay(Folder ListOffolders) {
            this.ListOffolders = ListOffolders;
        }

        public List<StudyMaterial> returnStudyMaterialsInFolder(String folderName){
            List<StudyMaterial> ListOfSM = ListOffolders.returnfolderStudyMaterials(folderName);
            return ListOfSM;

        }
    public Folder returnFolders(){

        return ListOffolders;

    }

}
