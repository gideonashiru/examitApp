package comp3350.examit.presentation;
import android.util.Log;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import comp3350.examit.R;
import comp3350.examit.application.Main; // Assuming you have a Main class for setting the DB path

public class HomePageActivity extends Activity {

    private Button buttonSignUp;
    private Button buttonLogin;

    private Button buttonList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set your layout. Make sure the layout file name matches.
        setContentView(R.layout.activity_home_page);

        // Copy the database from assets to device storage.
        copyDatabaseToDevice();

        checkDatabaseFile();

        // Initialize the buttons
        buttonSignUp = (Button) findViewById(R.id.buttonSignUp);
        buttonLogin = (Button) findViewById(R.id.buttonLogin);
        buttonList = (Button) findViewById(R.id.buttonListTest);

        // Set click listeners
        buttonSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomePageActivity.this, SignUpActivity.class);
                startActivity(intent);
            }
        });

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomePageActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomePageActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        buttonList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomePageActivity.this, MaterialListActivity.class);
                startActivity(intent);
            }
        });
    }

    // Copies the database files from the assets folder to a private directory on the device.
    private void copyDatabaseToDevice() {
        final String DB_FOLDER = "db";
        Context context = getApplicationContext();
        // Get a private directory for the DB files.
        File dataDirectory = context.getDir(DB_FOLDER, Context.MODE_PRIVATE);
        AssetManager assetManager = getAssets();

        try {
            // List files inside the assets/db folder.
            String[] assetNames = assetManager.list(DB_FOLDER);
            if (assetNames != null) {
                // Prepend the folder name to each asset filename.
                for (int i = 0; i < assetNames.length; i++) {
                    assetNames[i] = DB_FOLDER + "/" + assetNames[i];
                }
                // Copy all assets to the dataDirectory.
                copyAssetsToDirectory(assetNames, dataDirectory);

                // Set the database path for your application.
                // For example, if your Main class holds the DB path, you can set it here:
                Main.setDBPathName(dataDirectory.toString() + "/" + Main.getDBPathName());
            }
        } catch (IOException ioe) {
            // Handle errors (you might want to show a message to the user)
            ioe.printStackTrace();
        }
    }

    // Helper method to copy the given asset files to the specified directory.
    public void copyAssetsToDirectory(String[] assets, File directory) throws IOException {
        AssetManager assetManager = getAssets();
        for (String asset : assets) {
            String[] components = asset.split("/");
            String copyPath = directory.toString() + "/" + components[components.length - 1];

            // Create a buffer and open streams.
            char[] buffer = new char[1024];
            int count;
            File outFile = new File(copyPath);

            if (!outFile.exists()) {
                InputStreamReader in = new InputStreamReader(assetManager.open(asset));
                FileWriter out = new FileWriter(outFile);

                count = in.read(buffer);
                while (count != -1) {
                    out.write(buffer, 0, count);
                    count = in.read(buffer);
                }
                out.close();
                in.close();
            }
        }
    }
    public void checkDatabaseFile() {
        Context context = getApplicationContext();
        // Assuming your DB file is copied into a directory named "db" in your app's private storage.
        File dbDir = context.getDir("db", Context.MODE_PRIVATE);
        // Create a File object for the ExamIt.script file.
        File dbFile = new File(dbDir, "ExamIt.script");

        if (dbFile.exists()) {
            Log.d("DBTest", "Database file exists: " + dbFile.getAbsolutePath());
        } else {
            Log.d("DBTest", "Database file does NOT exist at: " + dbFile.getAbsolutePath());
        }
    }
}
