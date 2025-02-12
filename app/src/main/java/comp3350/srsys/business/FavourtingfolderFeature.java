/*
* for theDB we will be using persistence.StudyMaterialPersistence.getlist() in the test file
* AddStudyMaterialtoFolder have different version , if the user didnt indecate which folder , the study material will be added to the default which is the "favourited"
*
* getMaterialsInFolderIndex will implement the auto delete part , since it will compare with the DB , and see if the study material is still in the db , if not remove it
* most of the method will be using it so it is kind of auto
*
*getMaterialsInFolder is just like getMaterialsInFolderIndex but do not return index list but the study material content
* */
package comp3350.srsys.business;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import comp3350.srsys.objects.StudyMaterial;
import comp3350.srsys.objects.favourtingFolder;
public class FavourtingfolderFeature {
    private final favourtingFolder ListOffolder;
    //this value store the data from study material db , it will change after we implement the database
    private List<StudyMaterial> StudyMaterialDB;
    public FavourtingfolderFeature(favourtingFolder Folders) {
        ListOffolder = Folders;
        StudyMaterialDB = null;
    }
    //function
    //set DB
    public void setStudyMaterialDataBase(List<StudyMaterial>  DB){
       this.StudyMaterialDB = DB;
    }
    //get the study material in a folder in list ,  return index list if success , else null
    // materialIDs.get(i).equals(DBinstance.getID()) , if the Study Material is removed , than the SID store in the folder will be removed
    //cannot call form others class since it only return a index list
    //helper function
    private List<Integer> getMaterialsInFolderIndex(String folderName) {
        List<String> materialIDs = ListOffolder.returnfolderStudyMaterials(folderName);
        List<Integer> returnList = new ArrayList<Integer>();
        if (StudyMaterialDB != null){
                if(materialIDs != null) {
                    for (int i = 0; i < materialIDs.size(); i++) {
                        for (int j = 0; j < StudyMaterialDB.size(); j++) {
                            boolean found = false;
                            StudyMaterial DBinstance = StudyMaterialDB.get(j);
                            if (materialIDs.get(i).equals(DBinstance.getID())) {
                                returnList.add(j);
                                found = true;
                                break;
                                //it will remove the SID in folder if fail to found the study material
                            } else if (j == StudyMaterialDB.size() - 1 && !found) {
                                System.out.print(materialIDs.get(i)+" : not found . might removed form the DataBase");
                                materialIDs.remove(i);

                            }


                        }
                    }
                }
            else{
                System.out.print("folder is empty");
            }
        }
        else{
            System.out.print("The Study Material database is not connected");
            return null;
        }
        return returnList;
    }
    //filter in the folder , with tags ArrayList<String> Tags , return index list if correct , or return null if faise
    //return study material that have the tags that that the user is searching
    // witll use the method form the study material fitter class
    public List<StudyMaterial> getMaterialsInFolderWithTags(String folderName ,ArrayList<String> TargetTags ) {
        List<Integer> FolderSMInindexList = getMaterialsInFolderIndex(folderName);
        List<StudyMaterial> FolderStudyMaterials = IndexToStudyMaterialinDB(FolderSMInindexList) ;
        List<Integer> returnList = new ArrayList<Integer>();
        if (TargetTags != null){

                for (int j = 0; j < FolderStudyMaterials.size(); j++) {
                    if (FolderStudyMaterials.get(j).getTags().containsAll(TargetTags)) {
                        returnList.add(j);
                    }
                }
        }
        else{
            System.out.print("Tags cannot be null");
            return null;
        }
        return IndexToStudyMaterialinDB(returnList);
    }
    public List<StudyMaterial> getMaterialsInFolderWithType(String folderName ,int type ) {
        List<Integer> FolderSMInindexList = getMaterialsInFolderIndex(folderName);
        List<StudyMaterial> FolderStudyMaterials = IndexToStudyMaterialinDB(FolderSMInindexList) ;
        List<Integer> returnList = new ArrayList<Integer>();
        if (type >0 && type<=4){

            for (int j = 0; j < FolderStudyMaterials.size(); j++) {
                if (FolderStudyMaterials.get(j).getType()==type) {
                    returnList.add(j);
                }
            }
        }
        else{
            System.out.print("type invaild ");
            return null;
        }
        return IndexToStudyMaterialinDB(returnList);
    }
    public List<StudyMaterial> getMaterialsInFolderWithTypeAndTags(String folderName ,ArrayList<String> TargetTags ,int type ) {
        List<Integer> FolderSMInindexList = getMaterialsInFolderIndex(folderName);
        List<StudyMaterial> FolderStudyMaterials = IndexToStudyMaterialinDB(FolderSMInindexList) ;
        List<StudyMaterial> returnList = new ArrayList<StudyMaterial>();
        if (type >0 && type<=4){
            //check type
            for (int j = 0; j < FolderStudyMaterials.size(); j++) {
                //if we found the target type and the target tags
                if (FolderStudyMaterials.get(j).getType()==type && FolderStudyMaterials.get(j).getTags().containsAll(TargetTags)) {
                    returnList.add(FolderStudyMaterials.get(j));
                }
            }


        }
        else{
            System.out.print("type invaild ");
            return null;
        }
        return returnList;
    }
    //use index list to get data list from the data base , and return a StudyMaterial list from the database
    //helper function
    private List<StudyMaterial>IndexToStudyMaterialinDB(List<Integer> indexList){
        List <StudyMaterial> returnStudyMaterial = new ArrayList<StudyMaterial>();
        if(StudyMaterialDB!=null){
            for(int i=0;i< indexList.size();i++){
                returnStudyMaterial.add(StudyMaterialDB.get(indexList.get(i)));
            }
            return returnStudyMaterial;
        }
        else{
            System.out.print("The Study Material database is not connected");
            return null;
        }

    }
    // return the Study Material list, simuilar to the index version
    public List<StudyMaterial> getMaterialsInFolder(String folder){
        List <Integer> indexList = getMaterialsInFolderIndex(folder);
        List <StudyMaterial> returnList= IndexToStudyMaterialinDB(indexList);
        if(returnList!= null){
            return returnList;
        }
        else{
            System.out.print("the folder is empty");
            return null;
        }

    }
    //put material in the folder




}
