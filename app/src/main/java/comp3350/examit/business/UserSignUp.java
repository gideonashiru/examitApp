package comp3350.examit.business;

import comp3350.examit.application.Services;
import comp3350.examit.objects.Student;
import comp3350.examit.objects.Teacher;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.utilities.PasswordManager;

public class UserSignUp {
    private UserPersistence userDatabase;

    public UserSignUp(UserPersistence database) {
        this.userDatabase = database;
    }


    public String registerUser(String username, String email, String password, String userType) {
        String errorMessage = "";

        // Basic field validation
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            errorMessage = "All fields are required.";
        } else if (!isValidEmail(email)) {
            errorMessage = "Invalid email format. Please enter a valid email address.";
        } else if (!isValidUsername(username)) {
            errorMessage = "Username can only contain letters, digits, underscores (3–15 chars).";
        } else if (!isValidPassword(password)) {
            errorMessage = "Password must be at least 6 characters long and should contain at least one digit.";
        } else if (userDatabase.checkUsernameExists(username)) {
            errorMessage = "Username is already taken.";
        } else if (userDatabase.checkUserExists(email)) {
            errorMessage = "Email is already registered.";
        } else if (!userType.equalsIgnoreCase("Student") && !userType.equalsIgnoreCase("Teacher")) {
            errorMessage = "Error: Invalid user type.";
        }

        // If any validation failed, return the error message.
        if (!errorMessage.isEmpty()) {
            return errorMessage;
        }

        // Hash the password before storing.
        String hashedPassword = PasswordManager.hashPassword(password);
        User newUser;
        if (userType.equalsIgnoreCase("Student")) {
            newUser = new Student(username, email, hashedPassword);
        } else {
            newUser = new Teacher(username, email, hashedPassword);
        }

        boolean success = userDatabase.addUser(newUser);
        return success ? userType + " signed up successfully!" : "Error: Could not create user. Try again!";
    }


    // Checks if an email is of the current format.
    private boolean isValidEmail(String email) {
        // A basic regex for email validation:
        //  - local-part: letters, digits, ._%+-
        //  - @
        //  - domain: letters, digits, .-
        //  - top-level domain: at least 2 letters
        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }


    // New Username Validation: // Only letters, digits, underscores, 3–15 characters
    private boolean isValidUsername(String username) {
        return username.matches("^[A-Za-z0-9_]{3,15}$");
    }

    // At least 6 characters, 1 digit, 1 lowercase,
    private boolean isValidPassword(String password) {
        String passwordRegex = "^(?=.*[0-9])(?=.*[a-z]).{6,}$";
        return password.matches(passwordRegex);
    }
}
