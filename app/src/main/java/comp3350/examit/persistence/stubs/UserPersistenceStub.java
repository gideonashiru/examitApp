package comp3350.examit.persistence.stubs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import comp3350.examit.objects.StudyMaterial;
import comp3350.examit.objects.User;
import comp3350.examit.persistence.UserPersistence;

public class UserPersistenceStub implements UserPersistence {
    private final List<User> users = new ArrayList<>();

    // create a public constructor, add dummy data

    @Override
    public boolean addUser(User user) {
        users.add(user);
        return true;
    }

    @Override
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

    @Override
    public boolean checkUsernameExists(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<StudyMaterial> getStudyMaterialsForUser(String userId) {
        return Collections.emptyList();
    }

    @Override
    public boolean updateUserXPData(User user) {
        // Find the user in the list and replace it with the updated user
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId().equals(user.getUserId())) {
                users.set(i, user);
                return true;
            }
        }
        return false;
    }
}
