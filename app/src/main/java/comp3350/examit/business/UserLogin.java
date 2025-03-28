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

        String result = "";
        if (email.isEmpty() || password.isEmpty()) {
            result = "Email and password are required.";
        }

        if (!isValidEmail(email)) {
            result = "Invalid email format.";
        }

        User user = userDatabase.getUserByEmail(email);

        if (user == null) {
            result = "User not found.";
        }


        if (user != null && !PasswordManager.verifyPassword(password, user.getPassword())) {
            result = "Incorrect password.";
        }
        
        // Set current user in both Services and UserSession
        if(user != null){
            Services.setCurrentUser(user);
            result = "Login successful! Welcome, " + user.getUsername() + ".";
        }

        return result;
    }

    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public User getUserByEmail(String email) {
        return userDatabase.getUserByEmail(email);
    }
}
