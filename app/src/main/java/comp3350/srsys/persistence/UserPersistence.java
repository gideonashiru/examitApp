package comp3350.srsys.persistence;

import comp3350.srsys.objects.User;

// Interface for Users Database
public interface UserPersistence {
    boolean addUser(User user);
    User getUserByEmail(String email);
    boolean checkUserExists(String email);

    boolean checkUsernameExists(String username);
}
