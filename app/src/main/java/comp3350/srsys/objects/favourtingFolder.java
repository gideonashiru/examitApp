package comp3350.srsys.objects;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
public class favourtingFolder {
    //foldername , list of the study material ID . the reason of only storing SID is because if someone delete the study material in db , the study material in favouring show also be deleted
    protected HashMap<String, List<String>> favourtingStudyMaterialsFolder;
    protected String CurrentUserName;
    protected String CurrentUserID;


    /**
     * studentMarks.put("Alice", 85);
     *studentMarks.remove("Alice", 90);  // Won't remove because value doesn't match
     * studentMarks.remove("Alice", 85);  // Removes because value matches
     */
    // favourting Student Material

    //default , there must be a favourited folder
    public favourtingFolder()
    {
        favourtingStudyMaterialsFolder = new HashMap<>();
        createfolder("favourited");
        CurrentUserName = null;
        CurrentUserID = null;
    }
    //add study material into the folder
    public void FavourtingStudyMaterial(String filename , String materialSID) {
        // have the folder
       if (favourtingStudyMaterialsFolder.containsKey(filename)){
         if(favourtingStudyMaterialsFolder.get(filename)!=null){
             List<String> folderList = favourtingStudyMaterialsFolder.get(filename);
             if(materialSID !=null){
                 assert folderList != null;
                 folderList.add(materialSID);
             }

         }
       }
    }
    //remove study material into the folder
    public void UnfavourtingStudyMaterial(String filename ,  String materialSID) {
        if (favourtingStudyMaterialsFolder.containsKey(filename)){

                List<String> folderList = favourtingStudyMaterialsFolder.get(filename);
                if(materialSID !=null){
                    assert folderList != null;
                    folderList.remove(materialSID);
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
        favourtingStudyMaterialsFolder.put(foldername, new ArrayList<String>());
        }
    }
}