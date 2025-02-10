package comp3350.srsys.tests.objects;

import static org.junit.Assert.*;
import org.junit.Test;
import comp3350.srsys.objects.Teacher;
import comp3350.srsys.objects.StudentTwo;
import comp3350.srsys.objects.User;

public class UserTest {

    @Test
    public void testTeacherGetUserType() {
        User user = new Teacher("John Doe", "john@example.com", "hashedPassword");
        // Check that getUserType() returns "Teacher"
        assertEquals("Teacher", user.getUserType());
        // Verify that a userId was generated
        assertNotNull(user.getUserId());
        assertFalse(user.getUserId().isEmpty());
    }

    @Test
    public void testStudentGetUserType() {
        User user = new StudentTwo("Jane Doe", "jane@example.com", "hashedPassword");
        // Check that getUserType() returns "Student"
        assertEquals("Student", user.getUserType());
        // Verify that a userId was generated
        assertNotNull(user.getUserId());
        assertFalse(user.getUserId().isEmpty());
    }

    @Test
    public void testUniqueUserIds() {
        Teacher teacher1 = new Teacher("Alice", "alice@example.com", "pass1");
        Teacher teacher2 = new Teacher("Bob", "bob@example.com", "pass2");
        // Check that each user has a unique userId
        assertNotEquals(teacher1.getUserId(), teacher2.getUserId());
    }
}
