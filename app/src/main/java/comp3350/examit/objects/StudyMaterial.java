package comp3350.examit.objects;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class StudyMaterial {

    private String SID; // unique identifier, auto generated in the constructor
    private String title;
    private String owner;
    private int materialType; // 1-flashcard, 2-study guide, 3-mockTest
    private ArrayList<Tag> tags = new ArrayList<>();  // Changed to store Tag objects

    // Default constructor: auto-generates a new UUID for SID
    public StudyMaterial() {
        SID = UUID.randomUUID().toString();
        owner = null;
        title = null;
        materialType = 0;
    }

    // Overloaded constructor for when an ID is provided.
    // If nSID is null, auto-generate a new UUID.
    public StudyMaterial(String nSID, String creator, String title, int type) {
        if(nSID == null) {
            this.SID = UUID.randomUUID().toString();
        } else {
            this.SID = nSID;
        }
        this.owner = creator;
        this.title = title;
        this.materialType = type;
        this.tags = new ArrayList<>();
    }

    // Add a single Tag object
    public void addTag(Tag tag) {
        // Optionally ensure that the tag's materialId matches this object's SID
        if (tag.getMaterialId() == null) {
            tag.setMaterialId(this.SID);
        }
        tags.add(tag);
    }

    // Get the list of Tag objects
    public ArrayList<Tag> getTags() {
        return tags;
    }

    // Retrieve a specific tag by index
    public Tag getTag(int index) {
        return tags.get(index);
    }

    public String getID() {
        return SID;
    }

    public void setID(String SID) {
        this.SID = SID;
    }

    // Getter and setter for owner
    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    // Getter and setter for title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter and setter for materialType
    public int getType() {
        return materialType;
    }

    public void setType(int materialType) {
        this.materialType = materialType;
    }

    // Bulk operations using a list of Tag objects

    // Add multiple tags
    public int addTags(List<Tag> newTags) {
        int successCount = 0;
        for (Tag tag : newTags) {
            if (!tags.contains(tag)) {  // Avoid duplicates
                if (tag.getMaterialId() == null) {
                    tag.setMaterialId(this.SID);
                }
                tags.add(tag);
                successCount++;
            }
        }
        return successCount;
    }

    // Remove multiple tags
    public int removeTags(List<Tag> tagsToRemove) {
        int successCount = 0;
        for (Tag tag : tagsToRemove) {
            if (tags.contains(tag)) {
                tags.remove(tag);
                successCount++;
            }
        }
        return successCount;
    }

    // Replace current tags with a new list of Tag objects
    public int modifyTags(List<Tag> newTags) {
        tags = new ArrayList<>(newTags);
        return tags.size();
    }

    // Check if all tags in the input list exist in the current tags
    public boolean checkTags(List<Tag> checkTags) {
        for (Tag tag : checkTags) {
            if (!tags.contains(tag)) {
                return false;
            }
        }
        return true;
    }

    // Convert all Tag objects to a single comma-separated string
    public String tagInOne() {
        StringBuilder result = new StringBuilder();
        for (Tag tag : tags) {
            result.append(tag.toString());
            result.append(", ");
        }
        if (result.length() != 0) {
            result.setLength(result.length() - 2);  // Remove trailing comma and space
        }
        return result.toString();
    }

    // toString() method for debugging and display
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append(this.title).append(" ");
        result.append(this.owner).append(" ");
        if (materialType == 1) {
            result.append("flashcard ");
        } else if (materialType == 2) {
            result.append("studyguide ");
        } else {
            result.append("mock ");
        }
        for (Tag tag : tags) {
            result.append(tag.toString());
            result.append(" ");
        }


        return result.toString();
    }
}
