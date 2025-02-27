package comp3350.examit.business;


import java.util.ArrayList;
import java.util.List;

import comp3350.examit.objects.StudyMaterial;

public class DBTotalTags {
    private ArrayList<String> TagsList ;
    //this value store the data from study material db , it will change after we implement the database
    private List<StudyMaterial> StudyMaterialDB;
    public DBTotalTags() {
        TagsList = new ArrayList<String>();
        StudyMaterialDB = null;
    }
    //constructor with DB version
    public DBTotalTags(List<StudyMaterial>  DB) {
        TagsList = new ArrayList<String>();
        StudyMaterialDB = DB;
    }


    //function
    //set DB
    public void setStudyMaterialDataBase(List<StudyMaterial>  DB){
        StudyMaterialDB = DB;
    }


    public ArrayList<String> TagsInDB (){
        if(!StudyMaterialDB.isEmpty()|| StudyMaterialDB!=null){
            for(int i=0;i<StudyMaterialDB.size();i++){
                ArrayList<String>  currentSMTags = StudyMaterialDB.get(i).getTags();
                for(int j=0;j<currentSMTags.size();j++){
                    if(!TagsList.contains(currentSMTags.get(j))){
                        TagsList.add(currentSMTags.get(j));
                    }
                }

            }
            return TagsList;
        }
        else{
            System.out.println("no dataBase insert");
            return null;
        }

    }
}
