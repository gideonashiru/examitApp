package comp3350.srsys.presentation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import comp3350.srsys.R;

public class HomePageActivity extends Activity {
    private Button buttonSignUp;
    private Button buttonLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Make sure to reference the correct layout file name.
        // If your file is "activity_home_page.xml", then use R.layout.activity_home_page.
        setContentView(R.layout.activity_home_page);

        // Initialize the buttons from the layout
        buttonSignUp = (Button) findViewById(R.id.buttonSignUp);
        buttonLogin = (Button) findViewById(R.id.buttonLogin);

        // Set click listener for the Sign Up button
        buttonSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Navigate to SignUpActivity when Sign Up is clicked
                Intent intent = new Intent(HomePageActivity.this, SignUpActivity.class);
                startActivity(intent);
            }
        });

        // Set click listener for the Login button
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // For now, display a Toast message indicating that login is not implemented
                Toast.makeText(HomePageActivity.this, "Login not implemented", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
