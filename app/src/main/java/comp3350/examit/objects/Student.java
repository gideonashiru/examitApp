package comp3350.examit.objects;

// sub class of the user abstract class
public class Student extends User {

    public Student(String username, String email, String password) {
        super(username, email, password);
    }
    public Student(String id, String username, String email, String password) {
        super(id, username, email, password);
    }

    @Override
    public String getUserType() {
        return "Student";
    }
}
