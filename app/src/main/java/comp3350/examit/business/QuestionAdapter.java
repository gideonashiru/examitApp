package comp3350.examit.business;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import comp3350.examit.R;
import comp3350.examit.objects.TestQuestion;

public class QuestionAdapter extends RecyclerView.Adapter<QuestionAdapter.QuestionViewHolder> {
    private List<TestQuestion> questions;

    public QuestionAdapter(List<TestQuestion> questions) {
        this.questions = questions;
    }

    @NonNull
    @Override
    public QuestionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_mocktest_layout, parent, false);
        return new QuestionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuestionViewHolder holder, int position) {
        holder.itemText.setText(questions.get(position).getQuestion());
    }

    @Override
    public int getItemCount() {
        return questions.size();
    }

    // Inner ViewHolder Class
    public static class QuestionViewHolder extends RecyclerView.ViewHolder {
        TextView itemText;

        public QuestionViewHolder(@NonNull View itemView) {
            super(itemView);
            itemText = itemView.findViewById(R.id.mockTestRecyclerView);
        }
    }
}
