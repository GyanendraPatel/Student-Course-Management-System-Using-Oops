package features;

import java.util.ArrayList;
import models.CourseModel;
import models.LoginModel;
import models.User;
import util.Utils;

public class EnrollmentManagement {
    private final ArrayList<User> users;
    private final ArrayList<CourseModel> courses;

    public EnrollmentManagement(ArrayList<User> users, ArrayList<CourseModel> courses) {
        this.users = users;
        this.courses = courses;
    }

    public boolean enrollStudentToCourse(User student, CourseModel course) {
        if (student == null || course == null) return false;
        if (!"student".equalsIgnoreCase(student.getUserType())) return false;
        // Ensure course exists
        CourseModel found = null;
        for (CourseModel c : courses) {
            if (c.getCourseId() == course.getCourseId()) { found = c; break; }
        }
        if (found == null) return false;
        // Prevent duplicate
        for (CourseModel c : student.getCourses()) {
            if (c.getCourseId() == course.getCourseId()) return false;
        }
        student.getCourses().add(found);
        return true;
    }

    public boolean removeCourseFromStudent(User student, int courseId) {
        if (student == null) return false;
        return student.getCourses().removeIf(c -> c.getCourseId() == courseId);
    }

    public User login(LoginModel login) {
        if (login == null || login.getEmail() == null || login.getPassword() == null) return null;
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(login.getEmail()) && u.getPassword().equals(login.getPassword())) {
                return u;
            }
        }
        return null;
    }

    public boolean register(User user) {
        if (user == null) return false;
        if (!Utils.validateEmail(user.getEmail())) return false;
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(user.getEmail())) {
                return false; // duplicate
            }
        }
        users.add(user);
        return true;
    }
}
