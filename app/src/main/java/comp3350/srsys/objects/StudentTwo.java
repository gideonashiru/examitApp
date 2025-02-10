package comp3350.srsys.objects;

// sub class of the user abstract class
public class StudentTwo extends User {

    public StudentTwo(String username, String email, String password) {
        super(username, email, password);
    }

    @Override
    public String getUserType() {
        return "Student";
    }
}
