package comp3350.examit.application;
// Import statements for the classes you need
import java.util.List;

import comp3350.examit.objects.StudyGuide;
import comp3350.examit.persistence.StudyGuidePersistence;
import comp3350.examit.persistence.hsqldb.StudyGuidePersistenceHSQLDB;

public class Main {

    private static String dbName = "ExamIt";

    public static void setDBPathName(final String name) {
        try {
            Class.forName("org.hsqldb.jdbcDriver").newInstance();
        } catch (InstantiationException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        dbName = name;
    }

    public static String getDBPathName() {
        return dbName;
    }
}




