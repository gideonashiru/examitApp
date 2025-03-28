package comp3350.examit.presentation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import comp3350.examit.R;
import comp3350.examit.business.UserSignUp;
import comp3350.examit.application.Services;

public class SignUpActivity extends Activity {
    private EditText editTextUsername, editTextEmail, editTextPassword, editTextConfirmPassword;
    private Button buttonSignUp;
    private TextView textViewResult;
    private UserSignUp userSignUp;  // Business logic instance

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        // Initialize UI components
        editTextUsername = findViewById(R.id.editTextUsername);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextConfirmPassword = findViewById(R.id.editTextConfirmPassword);
        buttonSignUp = findViewById(R.id.buttonSignUp);
        textViewResult = findViewById(R.id.textViewResult);

        // Fetch the database instance from Services and inject into UserSignUp
        userSignUp = new UserSignUp(Services.getUserPersistence());

        // Set up click listener for the Sign Up button
        buttonSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleSignUp();
            }
        });
    }

    private void handleSignUp() {
        String username = editTextUsername.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();
        String confirmPassword = editTextConfirmPassword.getText().toString().trim();

        // Confirm Password Check
        if (!password.equals(confirmPassword)) {
            editTextConfirmPassword.setError("Passwords do not match.");
            return;
        }

        // Call the business logic registerUser method (now only with three parameters)
        String result = userSignUp.registerUser(username, email, password);

        // Set the result message in the TextView
        textViewResult.setText(result);
        // Optionally also show a toast
        Toast.makeText(this, result, Toast.LENGTH_SHORT).show();

        if (result.contains("signed up successfully")) {
            // Delay navigation for 2 seconds (2000 ms)
            new android.os.Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
                    startActivity(intent);
                    finish();
                }
            }, 2000); // 2000ms delay
        }
    }
}
