package comp3350.srsys.objects;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;

import comp3350.srsys.Study_Material.study_material;
import io.noties.markwon.Markwon;

public class StudyGuide extends study_material {
    private final String title;
    private final String content;

    public StudyGuide(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public void renderContent(@NonNull Context context, @NonNull TextView textView) {
        final Markwon markwon = Markwon.create(context);
        markwon.setMarkdown(textView, content);
    }
} 