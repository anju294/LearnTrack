
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class StudentService {

    private final ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String firstName, String lastName,
                           String email, String batch) {

        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName,
                lastName,
                email,
                batch
        );

        students.add(student);
        System.out.println("Student added successfully. ID: " + student.getId());
    }

    // Overloaded method
    public void addStudent(String firstName, String lastName, String batch) {

        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName,
                lastName,
                batch
        );

        students.add(student);
        System.out.println("Student added successfully. ID: " + student.getId());
    }

    public ArrayList<Student> listStudents() {
        return students;
    }

    public Student findStudentById(int id)
            throws EntityNotFoundException {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        throw new EntityNotFoundException(
                "Student not found with ID: " + id
        );
    }

    public void updateStudent(int id, String firstName,
                              String lastName, String email, String batch)
            throws EntityNotFoundException {

        Student student = findStudentById(id);

        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);

        System.out.println("Student updated successfully.");
    }

    public void removeStudent(int id)
            throws EntityNotFoundException {

        Student student = findStudentById(id);
        student.setActive(false);

        System.out.println("Student deactivated successfully.");
    }
}
