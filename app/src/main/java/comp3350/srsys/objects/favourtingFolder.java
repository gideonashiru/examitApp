/* This is a folder object
*
*
*
*
* */

package comp3350.srsys.objects;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;
public class favourtingFolder {
    //foldername , list of the study material ID . the reason of only storing SID is because if someone delete the study material in db , the study material in favouring show also be deleted
    protected LinkedHashMap<String, List<String>> favourtingStudyMaterialsFolder;
    protected String CurrentUserName;
    protected String CurrentUserID;


    /**
     *
     */
    // favourting Student Material

    //default , there must be a favourited folder
    public favourtingFolder()
    {
        favourtingStudyMaterialsFolder = new LinkedHashMap<>();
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
       else{
           System.out.print("Folder not found");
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


        }else{
            System.out.print("Folder not found");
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

    //get folder , if there is a folder with the name , return , else return null
    public  List<String> returnfolderStudyMaterials(String foldername) {
        if (favourtingStudyMaterialsFolder.containsKey(foldername)) {
            return favourtingStudyMaterialsFolder.get(foldername);
        }
        System.out.print("No such folder");
        return null;
    }
    public  String returnfolderStudyMaterialSID(String foldername , int index) {
        if (favourtingStudyMaterialsFolder.containsKey(foldername)) {
            List<String> TheContent = favourtingStudyMaterialsFolder.get(foldername);
            if(index<TheContent.size()){
                return TheContent.get(index);
            }
            else{
                System.out.print("target not found");
            }


        }
        System.out.print("No such folder");
        return null;
    }
    //return the default folder , which is favourited
    public  List<String> returnfolderStudyMaterials() {
        if (favourtingStudyMaterialsFolder.containsKey("favourited")) {
            return favourtingStudyMaterialsFolder.get("favourited");
        }
        return null;
    }
    public  String returnfolderName(int index) {
            List <String> FoldersName = new ArrayList<>(favourtingStudyMaterialsFolder.keySet());
            return FoldersName.get(index);


    }
}