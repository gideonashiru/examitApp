package comp3350.examit.utilities;

import java.util.ArrayList;
import java.util.List;

import comp3350.examit.business.RatingHelper;
import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.Tag;
import comp3350.examit.persistence.TagPersistence;

public class SMAccess {

    public static int addTags(StudyMaterial sm, String tagString){
        int count = 0;
        List<Tag> listOfTags = new ArrayList<Tag>();
        List<String> listOfTagStrings = List.of(tagString.split(","));
        for(String oneString: listOfTagStrings) {
            if(!oneString.isEmpty()){
                //Tag newTag = new Tag(sm.getID(), oneString);
                System.out.println(sm.getID());
                System.out.println(tagString);
                sm.addTagByPro(sm.getID(), tagString);
                count++;
            }
        }


        return count;
    }


    // Convert all Tag objects to a single comma-separated string
    public static String tagInOne(StudyMaterial studyMaterial) {
        StringBuilder result = new StringBuilder();
        List<Tag> listOfTags = studyMaterial.getTags();
        for (Tag tag : listOfTags) {
            result.append(tag.toString());
            result.append(", ");
        }
        if (result.length() != 0) {
            result.setLength(result.length() - 2);  // Remove trailing comma and space
        }
        return result.toString();
    }

    public static void getTags(StudyMaterial studyMaterial, TagPersistence tagDB){
        studyMaterial.addTags(tagDB.getTagsByMaterialId(studyMaterial.getID()));
    }

    public static double getAvgRatingBySMID(StudyMaterial sm){
        //return 0 mean not record
        return RatingHelper.getRatingById(sm.getID());

    }
    public static int getPeopleRatedBySMID(StudyMaterial sm){
        //return 0 mean not record
        return RatingHelper.getNumOfPeopleRatedById(sm.getID());
    }

    public static void uploadRating(String smID , double newRating){
        RatingHelper.setRatingById(smID, newRating);
    }


}
