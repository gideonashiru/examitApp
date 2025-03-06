package comp3350.examit.objects;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;

import io.noties.markwon.Markwon;

public class StudyGuide extends StudyMaterial {
    private int guideId;      // The primary key in the studyGuides table(auto incremented)
    private String title;
    private String content;


    public StudyGuide(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // Constructor for brand-new study guides (not yet in DB).
    // We pass null for SID initially, or any placeholder, since the DB will generate it.
    // We also set materialType = 2 for a StudyGuide in your schema.
    public StudyGuide(String owner, String title, String content) {
        super(null, owner, title, 2);   // super(SID, owner, materialType)
        this.guideId = -1;       // Not yet assigned by DB
        this.title = title;
        this.content = content;
    }

    // Overloaded constructor if you want to set everything at once (optional):
    public StudyGuide(String SID, String owner, int guideId, String title, String content) {
        super(SID, owner, title,2);
        this.guideId = guideId;
        this.title = title;
        this.content = content;
    }


    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String Content) {
        this.content = content;
    }
    public int getGuideId() {
        return guideId;
    }
    public void setGuideId(int guideId) {
        this.guideId = guideId;
    }

    public void renderContent(@NonNull Context context, @NonNull TextView textView) {
        final Markwon markwon = Markwon.create(context);
        markwon.setMarkdown(textView, content);
    }
}