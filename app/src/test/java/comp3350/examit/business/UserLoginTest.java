package comp3350.examit.business;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import comp3350.examit.business.UserLogin;
import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.persistence.stubs.UserPersistenceStub;
import comp3350.examit.objects.User;
import comp3350.examit.utilities.PasswordManager;

public class UserLoginTest {
    private UserLogin userLogin;
    private UserPersistence userDatabase;

    @Before
    public void setUp() {
        // Initialize the stub persistence
        userDatabase = new UserPersistenceStub();
        userLogin = new UserLogin(userDatabase);

        // Prepopulate stub with test users (store hashed passwords)
        // Now we create Users directly rather than Student or Teacher.
        userDatabase.addUser(new User("Alice", "alice@example.com", PasswordManager.hashPassword("password123")));
        userDatabase.addUser(new User("Bob", "bob@example.com", PasswordManager.hashPassword("securePass")));
    }

    @Test
    public void testSuccessfulLoginAlice() {
        String result = userLogin.loginUser("alice@example.com", "password123");
        assertEquals("Login successful! Welcome, Alice.", result);
    }

    @Test
    public void testSuccessfulLoginBob() {
        String result = userLogin.loginUser("bob@example.com", "securePass");
        assertEquals("Login successful! Welcome, Bob.", result);
    }

    @Test
    public void testLoginWithNonExistentUser() {
        String result = userLogin.loginUser("unknown@example.com", "randomPassword");
        assertEquals("User not found.", result);
    }

    @Test
    public void testLoginWithIncorrectPassword() {
        String result = userLogin.loginUser("alice@example.com", "wrongPassword");
        assertEquals("Incorrect password.", result);
    }

    @Test
    public void testLoginWithEmptyFields() {
        String result = userLogin.loginUser("", "password123");
        assertEquals("Email and password are required.", result);

        result = userLogin.loginUser("alice@example.com", "");
        assertEquals("Email and password are required.", result);
    }

    @Test
    public void testLoginWithInvalidEmailFormat() {
        String result = userLogin.loginUser("invalid-email", "password123");
        assertEquals("Invalid email format.", result);

        result = userLogin.loginUser("missingatsign.com", "password123");
        assertEquals("Invalid email format.", result);
    }
}
