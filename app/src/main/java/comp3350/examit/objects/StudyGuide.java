package comp3350.examit.objects;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;

import io.noties.markwon.Markwon;

public class StudyGuide extends StudyMaterial {
    private String content;


    public StudyGuide(String title,String owner, String content) {
        super(null, owner, title, 2);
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