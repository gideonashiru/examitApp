package comp3350.srsys.business;

import comp3350.srsys.objects.StudentTwo;
import comp3350.srsys.persistence.StudentPersistence;
import comp3350.srsys.objects.Student;
import comp3350.srsys.objects.Teacher;
import comp3350.srsys.objects.User;
import comp3350.srsys.persistence.StudentTwoPersistence;
import comp3350.srsys.utilities.PasswordManager;

public class UserSignUp {
    private StudentTwoPersistence userDatabase; // an Instance of a stub database that will hold users

    // constructor - initialize a user Database
    public UserSignUp(StudentPersistence database) {
        this.userDatabase = (StudentTwoPersistence) database;
    }

    // register a user for the first time, with credentials validation
    public String registerUser(String username, String email, String password, String userType) {
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            return "All fields are required.";
        }

        if (!isValidEmail(email)) {
            return "Invalid email format.";
        }

        if (password.length() < 6) {
            return "Password must be at least 6 characters long.";
        }

        if (userDatabase.checkUserExists(email)) {
            return "Email is already registered.";
        }

        // Hash password before storing
        String hashedPassword = PasswordManager.hashPassword(password);

        User newUser;
        if (userType.equalsIgnoreCase("Student")) {
            newUser = new StudentTwo(username, email, hashedPassword);
        } else if (userType.equalsIgnoreCase("Teacher")) {
            newUser = new Teacher(username, email, hashedPassword);
        } else {
            return "Error: Invalid user type.";
        }

        boolean success = userDatabase.addUser(newUser);
        return success ? userType + " signed up successfully!" : "Error: Could not create user. Try Again!";
    }

    // checks if an email is of the current format
    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }
}
