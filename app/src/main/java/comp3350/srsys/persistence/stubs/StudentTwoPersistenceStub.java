package comp3350.srsys.persistence.stubs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.srsys.objects.User;
import comp3350.srsys.persistence.StudentTwoPersistence;

public class StudentTwoPersistenceStub implements StudentTwoPersistence {
    private static final List<User> users = new ArrayList<>();

    @Override
    // add a users to the list of users
    public boolean addUser(User user) {
        users.add(user);
        return true;
    }

    @Override
    // returns a user on basis of their email
    public User getUserByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public boolean checkUserExists(String email) {
        return getUserByEmail(email) != null;
    }

}
