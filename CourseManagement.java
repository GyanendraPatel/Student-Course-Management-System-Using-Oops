package features;

import java.util.ArrayList;
import models.CourseModel;

public class CourseManagement {
    private final ArrayList<CourseModel> courses;

    public CourseManagement(ArrayList<CourseModel> courses) {
        this.courses = courses;
    }

    public boolean addCourse(CourseModel course) {
        if (course == null) return false;
        // Prevent duplicate id
        for (CourseModel c : courses) {
            if (c.getCourseId() == course.getCourseId()) {
                return false;
            }
        }
        courses.add(course);
        return true;
    }

    public boolean deleteCourse(int courseId) {
        return courses.removeIf(c -> c.getCourseId() == courseId);
    }
}
