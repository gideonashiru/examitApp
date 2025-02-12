package comp3350.srsys.business;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Filter;

import comp3350.srsys.objects.StudyMaterial;
public class StudyMaterialFilter {
    //filter by study material and grouping
    private List<StudyMaterial> TheList;
    private List<StudyMaterial> StudyMaterialDB;

    // need to call studymaterial DB
    public StudyMaterialFilter(List<StudyMaterial> TargetList) {
        TheList = TargetList;
        StudyMaterialDB = null;
    }
    public void setStudyMaterialDB(List<StudyMaterial>  DB){
        this.StudyMaterialDB = DB;
    }
    //return list of studyMaterial
    public List<StudyMaterial>FilterByTag(List<String> Tags){
        List<StudyMaterial> returnList = new ArrayList<StudyMaterial>();
                    if (Tags != null) {

                        for (int j = 0; j < TheList.size(); j++) {
                            if (TheList.get(j).getTags().containsAll(Tags)) {
                                returnList.add(TheList.get(j));
                            }
                        }
                    } else {
                        System.out.print("Tags cannot be null");
                        return null;
                    }
                return returnList;
    }
    // return list of Study material
    public List<StudyMaterial>FilterByType(int type){
        List<StudyMaterial> returnList = new ArrayList<StudyMaterial>();
        if (type>0 && type <=4) {

            for (int j = 0; j < TheList.size(); j++) {
                if (TheList.get(j).getType() == type) {
                    returnList.add(TheList.get(j));
                }
            }
        } else {
            System.out.print("wrong type");
            return null;
        }
        return returnList;
    }
    //filter that consider both factor
    public List<StudyMaterial> filterByTypeAndTag(int type, List<String> tags) {
        List<StudyMaterial> typeFiltered = FilterByType(type);
        List<StudyMaterial> returnList = new ArrayList<>();
        if(type>0 && type <=4){
            if(!tags.isEmpty()){
                for(int i=0;i<typeFiltered.size();i++){
                    if(typeFiltered.get(i).getTags().containsAll(tags)){
                        returnList.add(typeFiltered.get(i));
                    }
                }

            }
            else{
                System.out.println("tags cannot be empty");

            }
        }
        else{
            System.out.print("invlaid type");
        }



        return returnList;
    }

}
