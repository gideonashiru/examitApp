package comp3350.srsys.business;

import comp3350.srsys.objects.StudentTwo;
import comp3350.srsys.objects.Teacher;
import comp3350.srsys.objects.User;
import comp3350.srsys.persistence.UserPersistence;
import comp3350.srsys.utilities.PasswordManager;

public class UserSignUp {
    private UserPersistence userDatabase;

    public UserSignUp(UserPersistence database) {
        this.userDatabase = database;
    }

    // Register a user for the first time with credentials validation.
    public String registerUser(String username, String email, String password, String userType) {
        // Basic field validation
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            return "All fields are required.";
        }
        if (!isValidEmail(email)) {
            return "Invalid email format.";
        }
        if (password.length() < 6) {
            return "Password must be at least 6 characters long.";
        }

        // Check if the username is already taken
        if (userDatabase.checkUsernameExists(username)) {
            return "Username is already taken.";
        }

        // Check if the email is already registered
        if (userDatabase.checkUserExists(email)) {
            return "Email is already registered.";
        }

        // Hash the password before storing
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

    // Checks if an email is of the current format.
    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }
}
