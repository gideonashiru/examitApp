package comp3350.examit.objects;

// sub class of the user abstract class
public class Teacher extends User {
    public Teacher(String username, String email, String password) {
        super(username, email, password);
    }
    public Teacher(String id, String username, String email, String password) {
        super(id, username, email, password);
    }

    @Override
    public String getUserType() {
        return "Teacher";
    }
}
