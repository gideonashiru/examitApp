package comp3350.examit.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import comp3350.examit.R;
import com.google.android.material.button.MaterialButton;

public class CreateContentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_content);

        MaterialButton btnCreateFlashcard = findViewById(R.id.btnCreateFlashcard);
        MaterialButton btnCreateMocktest = findViewById(R.id.btnCreateMocktest);

        btnCreateFlashcard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CreateContentActivity.this, CreateFlashCardActivity.class);
                startActivity(intent);
            }
        });

        btnCreateMocktest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CreateContentActivity.this, CreateMocktestActivity.class);
                startActivity(intent);
            }
        });
    }
} 