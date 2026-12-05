
# LearnTrack - Student & Course Management System

A console-based Java application for managing students,
courses and enrollments.

## Technologies
- Core Java
- JDK 17
- ArrayList
- OOP
- Exception Handling

## Features
- Add, update and search students
- Deactivate students
- Add and manage courses
- Enroll students into courses
- View student enrollments
- Complete or cancel enrollments

## Project Structure
- entity: Entity classes
- service: Business logic
- ui: Console interface
- exception: Custom exceptions
- util: Utility classes

## Class Diagram

```mermaid
classDiagram
    Person <|-- Student
    Student "1" --> "*" Enrollment
    Course "1" --> "*" Enrollment

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName()
    }

    class Student {
        -String batch
        -boolean active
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
        -LocalDate enrollmentDate
        -String status
    }
```

## How to Run

Open the project in IntelliJ IDEA.
Run com.airtribe.learntrack.ui.Main.

## Storage
All records are stored in memory using ArrayList.
Data is reset when the application terminates.
