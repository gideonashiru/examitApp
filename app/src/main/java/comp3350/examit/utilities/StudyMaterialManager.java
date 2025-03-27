package comp3350.examit.utilities;

import java.util.LinkedHashMap;
import java.util.List;

import comp3350.examit.objects.Folder;
import comp3350.examit.objects.StudyMaterial;

public class StudyMaterialManager {

    public static void FavouringStudyMaterial(LinkedHashMap<String, List<StudyMaterial>> Folders, String filename, StudyMaterial materialSID) {
        // have the folder
        if (Folders.containsKey(filename)){
            if(Folders.get(filename)!=null){
                List<StudyMaterial> folderList = Folders.get(filename);
                if(materialSID !=null){
                    assert folderList != null;
                    folderList.add(materialSID);
                }

            }
        }
        else{
            throw new IllegalArgumentException("Folder not found: " + filename);
        }
    }
    //remove study material into the folder
    public static void UnfavouringStudyMaterial(LinkedHashMap<String, List<StudyMaterial>> Folders, String filename, String materialSID) {
        if (Folders.containsKey(filename)){

            List<StudyMaterial> folderList = Folders.get(filename);
            if(materialSID !=null){
                if( folderList != null){
                for(int i=0;i<folderList.size();i++){
                    StudyMaterial material = folderList.get(i);
                    if (material.getID().equals(materialSID)) {
                        folderList.remove(i);
                        break; // Stop after removing the first match
                    }
                }
                }
            }



        }else{
            throw new IllegalArgumentException("Folder not found: " + filename);
        }
    }
}
