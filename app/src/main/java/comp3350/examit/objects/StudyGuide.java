package comp3350.examit.objects;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import io.noties.markwon.Markwon;

public class StudyGuide extends StudyMaterial {
    private String content;

    // Corrected constructor: use 'title' for the superclass so getTitle() returns the right value.
    public StudyGuide(String title, String owner, String content) {
        super(null, owner, title, 2);
        this.content = content;
    }

    public StudyGuide(String id, String owner, String title, String content) {
        super(id, owner, title, 2);
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void renderContent(@NonNull Context context, @NonNull TextView textView) {
        final Markwon markwon = Markwon.create(context);
        markwon.setMarkdown(textView, content);
    }
}
