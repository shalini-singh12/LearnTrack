package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        System.out.println("====== LearnTrack =====");
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("MAIN MENU");
            //System.out.println("Please choose any one option from below: ");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");
            String choice = prompt("Please choose any one option: ");

            switch (choice) {
                case "1":
                    studentMenu();
                    break;
                case "2":
                    courseMenu();
                    break;
                case "3":
                    enrollmentMenu();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option you can only input from 1 to 3. Please choose from the menu.");
            }
        }
        System.out.println("Goodbye!");
    }

    // Student menu

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("STUDENT MENU");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Deactivate a student");
            System.out.println("0. Back");
            String choice = prompt("Please choose any one option:: ");

            try {
                switch (choice) {
                    case "1":
                        addStudent();
                        break;
                    case "2":
                        viewAllStudents();
                        break;
                    case "3":
                        searchStudent();
                        break;
                    case "4":
                        deactivateStudent();
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose from the menu.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addStudent() {
        String firstName = InputValidator.requireText(prompt("First name: "), "First name");
        String lastName = InputValidator.requireText(prompt("Last name: "), "Last name");
        String email = prompt("Email (optional): ");
        int batch = InputValidator.parseInt(prompt("Batch number: "), "Batch");

        Student student = studentService.addStudent(firstName, lastName, email, batch);
        System.out.println("Student added with ID " + student.getId() + ".");
    }

    private static void viewAllStudents() {
        ArrayList<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student student : students) {
            printStudent(student);
        }
    }

    private static void searchStudent() {
        int id = InputValidator.parseInt(prompt("Student ID: "), "Student ID");
        printStudent(studentService.findStudentById(id));
    }

    private static void deactivateStudent() {
        int id = InputValidator.parseInt(prompt("Student ID: "), "Student ID");
        studentService.deactivateStudent(id);
        System.out.println("Student " + id + " deactivated.");
    }

    private static void printStudent(Student student) {
        System.out.println("ID: " + student.getId() + " | " + student.getDisplayName()
                + " | Email: " + (student.getEmail().isEmpty() ? "-" : student.getEmail()) + " | " + (student.isActive() ? "Active" : "Inactive"));
    }

    // Course menu

    private static void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("COURSE MENU");
            System.out.println("1. Add new course");
            System.out.println("2. View all courses");
            System.out.println("3. Activate a course");
            System.out.println("4. Deactivate a course");
            System.out.println("0. Back");
            String choice = prompt("Please choose any one option:: ");

            try {
                switch (choice) {
                    case "1":
                        addCourse();
                        break;
                    case "2":
                        viewAllCourses();
                        break;
                    case "3":
                        setCourseActive(true);
                        break;
                    case "4":
                        setCourseActive(false);
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose from the menu.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addCourse() {
        String name = InputValidator.requireText(prompt("Course name: "), "Course name");
        String description = prompt("Description: ");
        int weeks = InputValidator.parseInt(prompt("Duration in weeks: "), "Duration");

        Course course = courseService.addCourse(name, description, weeks);
        System.out.println("Course added with ID " + course.getId() + ".");
    }

    private static void viewAllCourses() {
        ArrayList<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        for (Course course : courses) {
            System.out.println("ID: " + course.getId() + " | " + course.getCourseName()
                    + " | " + course.getDurationInWeeks() + " weeks" + " | " + (course.isActive() ? "Active" : "Inactive"));
        }
    }

    private static void setCourseActive(boolean active) {
        int id = InputValidator.parseInt(prompt("Course ID: "), "Course ID");
        if (active) {
            courseService.activateCourse(id);
            System.out.println("Course " + id + " activated.");
        } else {
            courseService.deactivateCourse(id);
            System.out.println("Course " + id + " deactivated.");
        }
    }

    // Enrollment menu

    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("ENROLLMENT MENU");
            System.out.println("1. Enroll a student in a course");
            System.out.println("2. View enrollments for a student");
            System.out.println("3. Mark enrollment as completed");
            System.out.println("4. Mark enrollment as cancelled");
            System.out.println("0. Back");
            String choice = prompt("Please choose any one option:: ");

            try {
                switch (choice) {
                    case "1":
                        enrollStudent();
                        break;
                    case "2":
                        viewEnrollmentsForStudent();
                        break;
                    case "3":
                        updateEnrollment(true);
                        break;
                    case "4":
                        updateEnrollment(false);
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose from the menu.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void enrollStudent() {
        int studentId = InputValidator.parseInt(prompt("Student ID: "), "Student ID");
        int courseId = InputValidator.parseInt(prompt("Course ID: "), "Course ID");

        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Enrolled. Enrollment ID: " + enrollment.getId() + ".");
    }

    private static void viewEnrollmentsForStudent() {
        int studentId = InputValidator.parseInt(prompt("Student ID: "), "Student ID");
        ArrayList<Enrollment> list = enrollmentService.listEnrollmentsForStudent(studentId);
        if (list.isEmpty()) {
            System.out.println("This student has no enrollments.");
            return;
        }
        for (Enrollment enrollment : list) {
            System.out.println("Enrollment " + enrollment.getId() + " | Course " + enrollment.getCourseId()
                    + " | " + enrollment.getEnrollmentDate() + " | " + enrollment.getStatus());
        }
    }

    private static void updateEnrollment(boolean completed) {
        int id = InputValidator.parseInt(prompt("Enrollment ID: "), "Enrollment ID");
        if (completed) {
            enrollmentService.markCompleted(id);
            System.out.println("Enrollment " + id + " marked as completed.");
        } else {
            enrollmentService.markCancelled(id);
            System.out.println("Enrollment " + id + " marked as cancelled.");
        }
    }

    // Helper

    private static String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
}