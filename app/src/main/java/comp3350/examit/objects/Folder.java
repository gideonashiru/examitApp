package comp3350.examit.objects;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;
public class Folder {




    //foldername , list of the study material ID . the reason of only storing SID is because if someone delete the study material in db , the study material in favouring show also be deleted
    protected LinkedHashMap<String, List<String>> Folders;
    protected String CurrentUserName;
    protected String CurrentUserID;






    public Folder(String FIleName)
    {
        Folders = new LinkedHashMap<>();
        createfolder(FIleName);
        CurrentUserName = null;
        CurrentUserID = null;
    }
    //add study material into the folder
    public void FavourtingStudyMaterial(String filename , String materialSID) {
        // have the folder
        if (Folders.containsKey(filename)){
            if(Folders.get(filename)!=null){
                List<String> folderList = Folders.get(filename);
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
        if (Folders.containsKey(filename)){

            List<String> folderList = Folders.get(filename);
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
        Folders.remove(filename);
    }
    // add folder
    public void createfolder(String foldername ) {
        if (!Folders.containsKey(foldername)) {
            Folders.put(foldername, new ArrayList<String>());
        }
    }

    //get folder , if there is a folder with the name , return , else return null
    public  List<String> returnfolderStudyMaterials(String foldername) {
        if (Folders.containsKey(foldername)) {
            return Folders.get(foldername);
        }
        System.out.print("No such folder");
        return null;
    }
    public  String returnfolderStudyMaterialSID(String foldername , int index) {
        if (Folders.containsKey(foldername)) {
            List<String> TheContent = Folders.get(foldername);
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
    public  String returnfolderName(int index) {
        List <String> FoldersName = new ArrayList<>(Folders.keySet());
        return FoldersName.get(index);


    }
    public  int returnfolderLength() {

        return Folders.size();


    }


}
