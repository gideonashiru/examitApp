package comp3350.examit.business;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.Folder;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.business.DBTotalTags;
public class MakeFolderByTags {

    private final Folder ListOffolder;
    //this value store the data from study material db , it will change after we implement the database
    private List<StudyMaterial> StudyMaterialDB;
    private DBTotalTags tagsfilter;
    public MakeFolderByTags() {
        ListOffolder = new Folder();
        StudyMaterialDB = null;
        tagsfilter=null;
    }
    public MakeFolderByTags(List<StudyMaterial>  DB) {
        ListOffolder = new Folder();
        StudyMaterialDB = DB;
        tagsfilter = new DBTotalTags(DB);
    }
    public void MakeFolders(){
        ArrayList<String> ListOfTags = tagsfilter.TagsInDB();
        for(int i=0;i< ListOfTags.size();i++){
            ListOffolder.createfolder(ListOfTags.get(i));
        }
    }
    public void inputFoldersStudyMaterial(){
        //currently all the folder are empty
        for(int i=0;i< ListOffolder.returnfoldersLength();i++){
           String currentFolderTag = ListOffolder.returnfolderName(i);
           //go to the DB add the Study material SID one by one into the folder
            for(int j=0;j<StudyMaterialDB.size();j++){
                StudyMaterial currentStudyMaterial = StudyMaterialDB.get(j);
                ArrayList<String> currentStudyMaterialTags = currentStudyMaterial.getTags();
                if(currentStudyMaterialTags.contains(currentFolderTag)){
                    ListOffolder.FavourtingStudyMaterial(currentFolderTag,currentStudyMaterial.getID());
                }
            }
        }
    }

}
