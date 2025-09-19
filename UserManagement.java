package features;

import java.util.ArrayList;
import models.User;

public class UserManagement {
    private final ArrayList<User> users;

    public UserManagement(ArrayList<User> users) {
        this.users = users;
    }

    public boolean addStudent(User student) {
        if (student == null) return false;
        // prevent duplicate email
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(student.getEmail())) {
                return false;
            }
        }
        users.add(student);
        return true;
    }

    public boolean deleteStudent(String email) {
        if (email == null) return false;
        return users.removeIf(u -> u.getEmail().equalsIgnoreCase(email) && "student".equalsIgnoreCase(u.getUserType()));
    }
}
