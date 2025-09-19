# Console Student-Course Management (Java)

A fully dynamic, menu-driven Java console application using packages and ArrayList as the in-memory database. Includes input validation and exception handling. Designed to compile and run with `javac/java` directly.

## Packages and Structure

```
src/
  main/Main.java              # Entry point with menus (Login, Register, Exit)
  models/User.java            # User model (admin | student), holds enrolled courses
  models/CourseModel.java     # Course model
  models/LoginModel.java      # Login DTO
  util/Utils.java             # ID generators, email validation, safe input helpers
  features/UserManagement.java        # Add/Delete students
  features/CourseManagement.java      # Add/Delete courses
  features/EnrollmentManagement.java  # Login/Register, Enroll/Remove courses
```

## Features

- In-memory DB using ArrayList
- Role-based login (admin/student)
- Admin menu
  - Add student
  - Delete student
  - Add course
  - Delete course
- Student menu
  - Enroll in course
  - Remove course
  - View my courses
- Validation and exceptions for invalid inputs and duplicates

## Default Data

- A default admin is seeded:
  - Email: `admin@site.com`
  - Password: `admin123`

## Build and Run (Windows PowerShell)

Requirements: JDK 8+ on PATH (javac, java).

-----

## Usage Walkthrough

1) On start, choose:
- 1 Login
- 2 Register
- 3 Exit

2) Login as admin (email `admin@site.com`, password `admin123`) to manage students/courses.

3) Register a new student to try the student flow, then log in as that student to enroll/remove/view courses.

## Error Handling Examples

- Safe numeric input: invalid numbers are re-prompted
- Empty strings are rejected for required fields
- Email format is validated during registration
- Duplicate emails or duplicate enrollments are prevented
- Login returns `null` for wrong credentials (handled with messages)

## Notes

- Data is in-memory and resets each run.
- Course IDs and User IDs are randomly generated for demo purposes.
- All classes include correct `package` declarations and imports so `javac` compiles without extra configuration.
