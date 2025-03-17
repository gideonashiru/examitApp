package comp3350.examit.objects;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


//Kunhao: We will need a toString() method implemented, it provides text to display.
//For each object, an xml defines the UI layout, an activity class controls the display flow with the xml.
//A list object can be used to store data, and ArrayAdaptor uses the list and layouts specified to print stuff, it calls toString().
//The sample project overrides getView() in ArrayAdaptor, it controls views for each item.
//R.id.something identifies an element in the UI, like a button. Similar to getElementbyID in HTML, findViewById use this to locate a button.
//Some use android.r.id which is builtin xml, you need to google them to see the layout and items available, sample project uses simple_list_item_activated_2 which consists of 2 text fields
//I wonder if we can check sample builtin xmls in android studio, I don't see the option

public class StudyMaterial
{

    private String SID;

    private String title;
    private String owner;
    private int materialType; // 1-flashcard 2-studyguide 3-mockTestz
    private ArrayList<String> Tags = new ArrayList<String>();


    public StudyMaterial()
    {
        SID = UUID.randomUUID().toString();;
        owner = null;
        title = null;
        materialType = 0;
    }


    public StudyMaterial(String nSID , String creator , String title, int type)
    {
        SID = nSID;
        owner = creator;
        this.title = title;
        materialType = type;
    }
    public void addTag(String tagname)
    {
        Tags.add(tagname);
    }
    public ArrayList<String> getTags(){
        return Tags;
    }

    //Kunhao: Is this method helpful? Since it's a list, it's not really ordered, nor would the caller know the indices to call this.
    //For example, we can do subject-author-whatever-something..., then we can retrieve from certain index to learn specific information
    //Then we also need to change the insertion, the request must be formatted to provide the order.
    //Also check for input, only the first couple tags can be accessed by index so we don't get out-of-bound.
    //Also initialize them with null values
    public String Tag(int index){
        return Tags.get(index);
    }

    public String getID(){
        return SID;
    }
    public void setID(String SID) {
        this.SID = SID;
    }
    // Getter and setter for owner
    public String getOwner() {
        return owner;
    }

    public String getTitle() { return title;}
    public void setTitle(String title) { this.title = title;}

    public void setOwner(String owner) {
        this.owner = owner;
    }
    // Getter and setter for materialType
    public int getType() {
        return materialType;
    }

    public void setType(int materialType) {
        this.materialType = materialType;
    }

    //Kunhao's part below
    //Processing using lists instead of independent items
    //Return how many tags were successfully changed for test purposes
    //Using remove() assumes that we are not having duplicates, which addTags() ensures.
    //Probably a set object would be better but more trouble?
    public int addTags(List<String> tags){

        int successCount = 0;
        int totalCount = tags.size();
        for(int i=0; i < totalCount; i++){

            if(!Tags.contains(tags.get(i))){
                Tags.add(tags.get(i));
                successCount++;
            }

        }

        return successCount;
    }

    public int removeTags(List<String> tags){

        int successCount = 0;
        int totalCount = tags.size();
        for(int i=0; i < totalCount; i++){

            if(Tags.contains(tags.get(i))){
                Tags.remove(tags.get(i));
                successCount++;
            }

        }

        return successCount;
    }

    //Replace tags with a new list
    public int modifyTags(List<String> tags){

        Tags = new ArrayList<String>();
        int successCount = 0;

        for(String tag : tags){
            Tags.add(tag);
            successCount++;
        }

        return successCount;
    }

    //Check for all tags in the input list, return true if everything matches, false otherwise
    //I try to only return at the end so it looks kinda weird
    public boolean checkTags(List<String> tags){

        int totalCount = tags.size();
        boolean result = true;
        for(int i=0; i < totalCount; i++){

            if(!Tags.contains(tags.get(i))){
                result = false;
                break;
            }

        }

        return result;
    }

    public String tagInOne(){

        StringBuilder result = new StringBuilder();
        for(String tag : this.Tags){
            result.append(tag);
            result.append(", ");
        }
        if(result.length() != 0){
            result.setLength(result.length() - 2);
        }
        return result.toString();
    }

    // toString() method for debugging and display
    @Override
    public String toString() {
//        return "StudyMaterial{" +
//                "SID='" + SID + '\'' +
//                ", owner='" + owner + '\'' +
//                ", materialType=" + materialType +
//                ", tags=" + tagInOne() +
//                '}';
        StringBuilder result = new StringBuilder();
        result.append(this.title);
        result.append(" ");
        result.append(this.owner);
        result.append(" ");
        if(materialType == 1){
            result.append("flashcard ");
        } else if (materialType == 2) {
            result.append("studyguide ");
        } else {
            result.append("mock ");
        }
        return result.toString();
    }


}
