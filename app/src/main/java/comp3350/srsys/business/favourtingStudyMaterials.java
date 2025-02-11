package comp3350.srsys.business;

import java.util.HashMap;
import java.util.List;
import comp3350.srsys.objects.User;
import comp3350.srsys.application.Services;
import comp3350.srsys.objects.StudyMaterial;
import java.util.ArrayList;
public class favourtingStudyMaterials {

    protected HashMap<String, List<StudyMaterial>> favourtingStudyMaterialsFolder;
    protected String CurrentUserName;
    protected String CurrentUserID;


    /**
     * studentMarks.put("Alice", 85);
     *studentMarks.remove("Alice", 90);  // Won't remove because value doesn't match
     * studentMarks.remove("Alice", 85);  // Removes because value matches
     */
    // favourting Student Material

    public favourtingStudyMaterials()
    {
        favourtingStudyMaterialsFolder = new HashMap<>();
        CurrentUserName = null;
        CurrentUserID = null;
    }
    //add study material into the folder
    public void FavourtingStudyMaterial(String filename , StudyMaterial material) {
        // have the folder
       if (favourtingStudyMaterialsFolder.containsKey(filename)){
         if(favourtingStudyMaterialsFolder.get(filename)!=null){
             List<StudyMaterial> folderList = favourtingStudyMaterialsFolder.get(filename);
             if(material !=null){
                 assert folderList != null;
                 folderList.add(material);
             }

         }
       }
    }
    //remove study material into the folder
    public void UnfavourtingStudyMaterial(String filename , StudyMaterial material) {
        if (favourtingStudyMaterialsFolder.containsKey(filename)){

                List<StudyMaterial> folderList = favourtingStudyMaterialsFolder.get(filename);
                if(material !=null){
                    assert folderList != null;
                    folderList.remove(material);
                }


        }
    }
    //remove folder
    public void removefolder(String filename ) {
        favourtingStudyMaterialsFolder.remove(filename);
    }
    // add folder
    public void createfolder(String foldername ) {
        if (!favourtingStudyMaterialsFolder.containsKey(foldername)) {
        favourtingStudyMaterialsFolder.put(foldername, new ArrayList<StudyMaterial>());
        }
    }
}