package comp3350.srsys.objects;

import java.util.UUID;

// abstract class, students and teachers will extend from Users
public abstract class User {
    protected String userId;  // Auto-generated for every user
    protected String username;
    protected String email;
    protected String password;

    public User(String username, String email, String password) {
        this.userId = UUID.randomUUID().toString(); // Generates unique ID
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Getters
    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    // Abstract method: subclasses must define their user type
    public abstract String getUserType();
}
