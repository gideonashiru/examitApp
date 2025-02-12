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
import comp3350.examit.business.UserLogin;
import comp3350.examit.application.Services;

public class LoginActivity extends Activity {
    private EditText editTextEmail, editTextPassword;
    private Button buttonLogin;
    private TextView textViewResult;
    private UserLogin userLogin;  // Business logic instance

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login); // Reference to XML layout

        // Initialize UI components
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        textViewResult = findViewById(R.id.textViewResult);

        // Inject UserLogin instance using Services
        userLogin = new UserLogin(Services.getUserPersistence());

        // Set up click listener for the Login button
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleLogin();
            }
        });
    }

    private void handleLogin() {
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        // Call business logic for authentication
        String result = userLogin.loginUser(email, password);

        // Display result (error or success)
        textViewResult.setText(result);
        Toast.makeText(this, result, Toast.LENGTH_SHORT).show();

        // If login is successful, navigate to HomeActivity
        if (result.startsWith("Login successful")) {
            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(intent);
            finish(); // Prevent user from going back to login page
        }
    }
}
