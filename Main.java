package main;

import java.util.ArrayList;
import java.util.Scanner;

import features.CourseManagement;
import features.EnrollmentManagement;
import features.UserManagement;
import models.CourseModel;
import models.LoginModel;
import models.User;
import util.Utils;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // In-memory DB
        ArrayList<User> users = new ArrayList<>();
        ArrayList<CourseModel> courses = new ArrayList<>();

        // Seed one admin
        User admin = new User(Utils.generateUserId(), "Admin", "admin@site.com", "0000000000", "admin123", "admin");
        users.add(admin);

        // Managers
        UserManagement userMgmt = new UserManagement(users);
        CourseManagement courseMgmt = new CourseManagement(courses);
        EnrollmentManagement enrollMgmt = new EnrollmentManagement(users, courses);

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = Utils.safeIntInput(sc, "Choose: ");
            switch (choice) {
                case 1:
                    handleLogin(enrollMgmt, courseMgmt, userMgmt);
                    break;
                case 2:
                    handleRegister(enrollMgmt);
                    break;
                case 3:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
    }

    private static void printMainMenu() {
        System.out.println("========================");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.println("========================");
    }

    private static void handleRegister(EnrollmentManagement enrollMgmt) {
        System.out.println("-- Register --");
        String username = Utils.safeStringInput(sc, "Username: ");
        String email = Utils.safeStringInput(sc, "Email: ");
        String phone = Utils.safeStringInput(sc, "Phone: ");
        String password = Utils.safeStringInput(sc, "Password: ");

        String typeInput = Utils.safeStringInput(sc, "Type (student/admin) [default student]: ");
        String userType = typeInput.trim().isEmpty() ? "student" : typeInput.trim().toLowerCase();
        if (!userType.equals("student") && !userType.equals("admin")) {
            System.out.println("Invalid type. Defaulting to student.");
            userType = "student";
        }

        User newUser = new User(Utils.generateUserId(), username, email, phone, password, userType);
        boolean ok = enrollMgmt.register(newUser);
        if (ok) System.out.println("Registration successful!");
        else System.out.println("Registration failed (invalid email or email already exists).");
    }

    private static void handleLogin(EnrollmentManagement enrollMgmt, CourseManagement courseMgmt, UserManagement userMgmt) {
        System.out.println("-- Login --\n");
        String email = Utils.safeStringInput(sc, "Email: ");
        String password = Utils.safeStringInput(sc, "Password: ");
        User logged = enrollMgmt.login(new LoginModel(email, password));
        if (logged == null) {
            System.out.println("Login failed. Please check email/password.");
            return;
        }
        System.out.println("Welcome, " + logged.getUsername() + "! You are logged in as " + logged.getUserType() + ".");

        if ("admin".equalsIgnoreCase(logged.getUserType())) {
            adminMenu(logged, courseMgmt, userMgmt);
        } else {
            studentMenu(logged, enrollMgmt, courseMgmt);
        }
    }

    private static void adminMenu(User admin, CourseManagement courseMgmt, UserManagement userMgmt) {
        boolean back = false;
        while (!back) {
            System.out.println("-- Admin Menu --");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Add Course");
            System.out.println("4. Delete Course");
            System.out.println("5. Logout");

            int ch = Utils.safeIntInput(sc, "Choose: ");
            switch (ch) {
                case 1:
                    addStudentFlow(userMgmt);
                    break;
                case 2:
                    deleteStudentFlow(userMgmt);
                    break;
                case 3:
                    addCourseFlow(courseMgmt);
                    break;
                case 4:
                    deleteCourseFlow(courseMgmt);
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
            System.out.println();
        }
    }

    private static void addStudentFlow(UserManagement userMgmt) {
        System.out.println("-- Add Student --");
        String username = Utils.safeStringInput(sc, "Student name: ");
        String email = Utils.safeStringInput(sc, "Email: ");
        String phone = Utils.safeStringInput(sc, "Phone: ");
        String password = Utils.safeStringInput(sc, "Password: ");
        User s = new User(Utils.generateUserId(), username, email, phone, password, "student");
        boolean ok = userMgmt.addStudent(s);
        if (ok) System.out.println("Student added."); else System.out.println("Failed to add (email exists).");
    }

    private static void deleteStudentFlow(UserManagement userMgmt) {
        System.out.println("-- Delete Student --");
        String email = Utils.safeStringInput(sc, "Student email: ");
        boolean ok = userMgmt.deleteStudent(email);
        if (ok) System.out.println("Student deleted (if existed and was a student)."); else System.out.println("Student not found.");
    }

    private static void addCourseFlow(CourseManagement courseMgmt) {
        System.out.println("-- Add Course --");
        String name = Utils.safeStringInput(sc, "Course name: ");
        String duration = Utils.safeStringInput(sc, "Duration: ");
        CourseModel c = new CourseModel(Utils.generateCourseId(), name, duration);
        boolean ok = courseMgmt.addCourse(c);
        if (ok) System.out.println("Course added: " + c);
        else System.out.println("Failed to add course (duplicate id). Try again.");
    }

    private static void deleteCourseFlow(CourseManagement courseMgmt) {
        System.out.println("-- Delete Course --");
        int id = Utils.safeIntInput(sc, "Course ID: ");
        boolean ok = courseMgmt.deleteCourse(id);
        if (ok) System.out.println("Course deleted."); else System.out.println("Course not found.");
    }

    private static void studentMenu(User student, EnrollmentManagement enrollMgmt, CourseManagement courseMgmt) {
        boolean back = false;
        while (!back) {
            System.out.println("-- Student Menu --");
            System.out.println("1. Enroll in course");
            System.out.println("2. Remove course");
            System.out.println("3. View my courses");
            System.out.println("4. Logout");

            int ch = Utils.safeIntInput(sc, "Choose: ");
            switch (ch) {
                case 1:
                    enrollFlow(student, enrollMgmt);
                    break;
                case 2:
                    removeCourseFlow(student, enrollMgmt);
                    break;
                case 3:
                    viewMyCourses(student);
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
            System.out.println();
        }
    }

    private static void enrollFlow(User student, EnrollmentManagement enrollMgmt) {
        System.out.println("-- Enroll --");
        int id = Utils.safeIntInput(sc, "Course ID to enroll: ");
        CourseModel temp = new CourseModel();
        temp.setCourseId(id);
        boolean ok = enrollMgmt.enrollStudentToCourse(student, temp);
        if (ok) System.out.println("Enrolled successfully."); else System.out.println("Failed to enroll (course missing or already enrolled).");
    }

    private static void removeCourseFlow(User student, EnrollmentManagement enrollMgmt) {
        System.out.println("-- Remove Course --");
        int id = Utils.safeIntInput(sc, "Course ID to remove: ");
        boolean ok = enrollMgmt.removeCourseFromStudent(student, id);
        if (ok) System.out.println("Removed."); else System.out.println("Course not in your list.");
    }

    private static void viewMyCourses(User student) {
        System.out.println("-- My Courses --");
        if (student.getCourses().isEmpty()) {
            System.out.println("No courses enrolled.");
            return;
        }
        for (CourseModel c : student.getCourses()) {
            System.out.println(c);
        }
    }
}
