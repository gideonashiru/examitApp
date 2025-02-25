package comp3350.examit.persistence.hsqldb;

import comp3350.examit.objects.User;
import comp3350.examit.persistence.UserPersistence;

public class UserPersistenceHSQLDB implements UserPersistence {

    @Override
    public boolean addUser(User user) {
        return false;
    }

    @Override
    public User getUserByEmail(String email) {
        return null;
    }

    @Override
    public boolean checkUserExists(String email) {
        return false;
    }

    @Override
    public boolean checkUsernameExists(String username) {
        return false;
    }
}
