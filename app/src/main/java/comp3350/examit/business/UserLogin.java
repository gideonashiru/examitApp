package comp3350.examit.business;

import comp3350.examit.application.Services;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.utilities.PasswordManager;

public class UserLogin {
    private final UserPersistence userDatabase;

    public UserLogin(UserPersistence database) {
        this.userDatabase = database;
    }

    public String loginUser(String email, String password) {
        String message;

        if (email == null || password == null || email.trim().isEmpty() || password.trim().isEmpty()) {
            message = "Email and password are required.";
        } else if (!isValidEmail(email)) {
            message = "Invalid email format.";
        } else {
            User user = userDatabase.getUserByEmail(email);
            if (user == null) {
                message = "User not found.";
            } else if (!PasswordManager.verifyPassword(password, user.getPassword())) {
                message = "Incorrect password.";
            } else {
                Services.setCurrentUser(user);
                message = "Login successful! Welcome, " + user.getUsername() + ".";
            }
        }

        return message;
    }

    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public User getUserByEmail(String email) {
        return userDatabase.getUserByEmail(email);
    }
}
