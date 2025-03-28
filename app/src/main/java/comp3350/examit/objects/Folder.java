package comp3350.examit.objects;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;
import comp3350.examit.utilities.StudyMaterialManager;
public class Folder {




    //foldername , list of the study material ID . the reason of only storing SID is because if someone delete the study material in db , the study material in favouring show also be deleted
    protected LinkedHashMap<String, List<StudyMaterial>> Folders;
    protected String CurrentUserName;
    protected String CurrentUserID;






    public Folder()
    {
        Folders = new LinkedHashMap<>();
        CurrentUserName = null;
        CurrentUserID = null;
    }
    //add study material into the folder
    public void FavourtingStudyMaterial(String foldername , StudyMaterial materialSID) {
        // have the folder
        StudyMaterialManager.FavouringStudyMaterial( Folders,  foldername ,  materialSID);
    }
    //remove study material into the folder
    public void UnfavourtingStudyMaterial(String foldername ,  String materialSID) {
        StudyMaterialManager.UnfavouringStudyMaterial( Folders,  foldername ,  materialSID);
    }
    //remove folder
    public void removefolder(String foldername ) {
        Folders.remove(foldername);
    }
    // add folder
    public void createfolder(String foldername ) {
        if (!Folders.containsKey(foldername)) {
            Folders.put(foldername, new ArrayList<StudyMaterial>());
        }
    }

    //get folder , if there is a folder with the name , return , else return null
    public  List<StudyMaterial> returnfolderStudyMaterials(String foldername) {
        if (Folders.containsKey(foldername)) {
            return Folders.get(foldername);
        }
        System.out.print("No such folder");
        return null;
    }
    public  String returnfolderStudyMaterialSID(String foldername , int index) {
        if (Folders.containsKey(foldername)) {
            List<StudyMaterial> TheContent = Folders.get(foldername);
            if(index<TheContent.size()){
                return TheContent.get(index).getID();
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
    public  int returnfoldersLength() {

        return Folders.size();


    }


}
