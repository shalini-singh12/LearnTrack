# LearnTrack - Student & Course Management System

LearnTrack is a console application made in Core Java. It lets an admin manage students, courses and enrollments using a simple text menu. The data is stored in memory using ArrayList, so it is lost when the program is closed.

I made this project to practice the basics of Java: classes, constructors, static, inheritance, polymorphism, ArrayList and exception handling.

## What it can do

Students
- add a new student
- see all students
- search a student by ID
- deactivate a student (the student is not deleted, only marked inactive)

Courses
- add a new course
- see all courses
- activate or deactivate a course

Enrollments
- enroll a student in a course
- see all enrollments of a student
- mark an enrollment as completed or cancelled

If the user types something wrong, like a letter instead of a number, an empty name, an ID that does not exist or a wrong menu option, the program shows a message and keeps running.

## Project structure

```
LearnTrack/
├── README.md
├── docs/
│   ├── Setup_Instructions.md
│   ├── JVM_Basics.md
│   └── Design_Notes.md
└── src/com/airtribe/learntrack/
    ├── entity/       Person, Student, Trainer, Course, Enrollment, EnrollmentStatus
    ├── service/      StudentService, CourseService, EnrollmentService
    ├── ui/           Main (the menu), HelloWorld
    ├── exception/    EntityNotFoundException, InvalidInputException
    └── util/         IdGenerator, InputValidator
```

- entity has the classes that hold data
- service has the logic (add, find, update, list)
- ui has Main, which only shows the menu, reads the input and calls the services
- exception has my own exceptions
- util has small helper classes

## How to compile and run

You need JDK 17 or newer. Open a terminal in the project folder and run:

```
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.ui.Main
```

You can also open the project in IntelliJ IDEA and run the main method of Main.

## Class diagram

```mermaid
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }
    class Student {
        -int batch
        -boolean active
        +getDisplayName() String
    }
    class Trainer {
        +getDisplayName() String
    }
    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }
    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -String enrollmentDate
        -EnrollmentStatus status
    }
    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }
    class StudentService {
        -ArrayList students
        +addStudent(Student) Student
        +addStudent(String, String, String, int) Student
        +findStudentById(int) Student
        +listStudents() ArrayList
        +updateStudent(int, int)
        +updateStudent(int, String, String)
        +deactivateStudent(int)
        +removeStudent(int)
    }
    class CourseService {
        -ArrayList courses
        +addCourse(Course) Course
        +addCourse(String, String, int) Course
        +findCourseById(int) Course
        +listCourses() ArrayList
        +activateCourse(int)
        +deactivateCourse(int)
    }
    class EnrollmentService {
        -ArrayList enrollments
        +enrollStudent(int, int) Enrollment
        +findEnrollmentById(int) Enrollment
        +listEnrollmentsForStudent(int) ArrayList
        +markCompleted(int)
        +markCancelled(int)
    }
    class IdGenerator {
        -int studentIdCounter$
        -int courseIdCounter$
        -int enrollmentIdCounter$
        +getNextStudentId()$ int
        +getNextCourseId()$ int
        +getNextEnrollmentId()$ int
    }
    class InputValidator {
        +parseInt(String, String)$ int
        +requireText(String, String)$ String
    }
    class RuntimeException
    class EntityNotFoundException
    class InvalidInputException
    class Main {
        +main(String[])$ void
    }

    Person <|-- Student
    Person <|-- Trainer
    RuntimeException <|-- EntityNotFoundException
    RuntimeException <|-- InvalidInputException

    Enrollment --> EnrollmentStatus
    Enrollment ..> Student : refers by studentId
    Enrollment ..> Course : refers by courseId

    StudentService o-- Student
    CourseService o-- Course
    EnrollmentService o-- Enrollment
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService

    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
    StudentService ..> EntityNotFoundException
    CourseService ..> EntityNotFoundException
    EnrollmentService ..> InvalidInputException

    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
    Main ..> InputValidator
    InputValidator ..> InvalidInputException
```

## Java concepts I used

- Encapsulation: all fields in the entity classes are private, with getters and setters.
- Constructor overloading: Student has two constructors (with and without email), and Enrollment has two (with and without status).
- Static: the counters and methods in IdGenerator, and the main method.
- Inheritance: Student and Trainer extend Person and call super in their constructors.
- Overriding: getDisplayName() is written in Person and overridden in Student and Trainer.
- Method overloading: addStudent, updateStudent and addCourse each have more than one version.
- Enum: EnrollmentStatus has ACTIVE, COMPLETED and CANCELLED.
- ArrayList: every service stores its data in an ArrayList.
- Exceptions: my own EntityNotFoundException and InvalidInputException, caught with try-catch in the menus.

## Documents

- [Setup Instructions](docs/Setup_Instructions.md)
- [JVM Basics](docs/JVM_Basics.md)
- [Design Notes](docs/Design_Notes.md)