package comp3350.examit.utils;
import androidx.test.platform.app.InstrumentationRegistry;

import com.google.common.io.Files;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;


import comp3350.examit.application.Main;

public class TestUtils {
    private static final File DB_SRC = new File("src/androidTest/java/main/assets/db/ExamIt.script");

        public static File copyDB() throws IOException {

//            final File target = File.createTempFile("temp-db", ".script");
//            Files.copy(DB_SRC, target);
//            Main.setDBPathName(target.getAbsolutePath().replace(".script", ""));
//            return target;

            InputStream inputStream = InstrumentationRegistry.getInstrumentation()
                    .getTargetContext().getAssets().open("db/ExamIt.script");

            File targetDir = InstrumentationRegistry.getInstrumentation().getTargetContext().getCacheDir();
            File target = new File(targetDir, "ExamIt.script");


            FileOutputStream outputStream = new FileOutputStream(target);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            outputStream.close();
            inputStream.close();

            Main.setDBPathName(target.getAbsolutePath().replace(".script", ""));
            return target;


        }
    }

