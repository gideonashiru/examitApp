package comp3350.examit.application;

import comp3350.examit.persistence.UserPersistence;
import comp3350.examit.persistence.stubs.UserPersistenceStub;

public class Services
{
    private static UserPersistence userPersistence = null;

    public static UserPersistence getUserPersistence() {
        if (userPersistence == null) {
            userPersistence = new UserPersistenceStub();  // Create instance only once
        }
        return userPersistence;
    }
}
