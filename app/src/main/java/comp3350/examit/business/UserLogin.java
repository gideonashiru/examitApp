package comp3350.examit.business;

import comp3350.examit.application.Services;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.utilities.PasswordManager;

public class UserLogin {
    private UserPersistence userDatabase;

    public UserLogin(UserPersistence database) {
        this.userDatabase = database;
    }

    public String loginUser(String email, String password) {
        if (email.isEmpty() || password.isEmpty()) {
            return "Email and password are required.";
        }

        if (!isValidEmail(email)) {
            return "Invalid email format.";
        }

        User user = userDatabase.getUserByEmail(email);
        if (user == null) {
            return "User not found.";
        }


        if (!PasswordManager.verifyPassword(password, user.getPassword())) {
            return "Incorrect password.";
        }
        
        // Set current user in both Services and UserSession
        Services.setCurrentUser(user);
        
        return "Login successful! Welcome, " + user.getUsername() + ".";
    }

    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public User getUserByEmail(String email) {
        return userDatabase.getUserByEmail(email);
    }
}
