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
        // Basic field validation
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            return "All fields are required.";
        }

        // Improved email check
        if (!isValidEmail(email)) {
            return "Invalid email format. Please enter a valid email address.";
        }

        // Improved username check
        if (!isValidUsername(username)) {
            return "Username can only contain letters, digits, underscores (3–15 chars).";
        }

        // Improved password check
        if (!isValidPassword(password)) {
            return "Password is too weak. It must be at least 8 characters long, " +
                    "contain at least one uppercase letter, one lowercase letter, " +
                    "one digit, and one special character.";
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
            newUser = new Student(username, email, hashedPassword);
        } else if (userType.equalsIgnoreCase("Teacher")) {
            newUser = new Teacher(username, email, hashedPassword);
        } else {
            return "Error: Invalid user type.";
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

    // At least 8 characters, 1 digit, 1 uppercase, 1 lowercase, 1 special char
    private boolean isValidPassword(String password) {
        String passwordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$";
        return password.matches(passwordRegex);
    }
}
