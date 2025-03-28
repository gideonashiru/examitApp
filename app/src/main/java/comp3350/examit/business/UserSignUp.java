package comp3350.examit.business;

import comp3350.examit.objects.User;
import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.utilities.PasswordManager;

public class UserSignUp {
    private UserPersistence userDatabase;

    public UserSignUp(UserPersistence database) {
        this.userDatabase = database;
    }

    public String registerUser(String username, String email, String password) {
        String errorMessage = "";

        // Basic field validation
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            errorMessage = "All fields are required.";
        } else if (!isValidEmail(email)) {
            errorMessage = "Invalid email format. Please enter a valid email address.";
        } else if (!isValidUsername(username)) {
            errorMessage = "Username can only contain letters, digits, underscores (3–15 chars).";
        } else if (!isValidPassword(password)) {
            errorMessage = "Password must be at least 6 characters long and should contain at least one digit and one lowercase letter.";
        } else if (userDatabase.checkUsernameExists(username)) {
            errorMessage = "Username is already taken.";
        } else if (userDatabase.checkUserExists(email)) {
            errorMessage = "Email is already registered.";
        }


        //If errors were not found, add the user to db
        if(errorMessage.isEmpty()){
            // Hash the password before storing.
            String hashedPassword = PasswordManager.hashPassword(password);
            User newUser = new User(username, email, hashedPassword);
            boolean success = userDatabase.addUser(newUser);
            errorMessage = success ? "User signed up successfully!" : "Error: Could not create user. Try again!";
        }



        return errorMessage;
    }

    // Checks if an email is in the current format.
    private boolean isValidEmail(String email) {
        // Basic regex for email validation.
        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }

    // Username validation: Only letters, digits, underscores, 3–15 characters.
    private boolean isValidUsername(String username) {
        return username.matches("^[A-Za-z0-9_]{3,15}$");
    }

    // Password validation: At least 6 characters, at least one digit and one lowercase letter.
    private boolean isValidPassword(String password) {
        String passwordRegex = "^(?=.*[0-9])(?=.*[a-z]).{6,}$";
        return password.matches(passwordRegex);
    }
}
