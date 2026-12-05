
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class EnrollmentService {

    private final ArrayList<Enrollment> enrollments = new ArrayList<>();

    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public void enrollStudent(int studentId, int courseId)
            throws EntityNotFoundException {

        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);

        if (!student.isActive()) {
            throw new IllegalArgumentException("Student is inactive.");
        }

        if (!course.isActive()) {
            throw new IllegalArgumentException("Course is inactive.");
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId
        );

        enrollments.add(enrollment);

        System.out.println("Enrollment successful. ID: " + enrollment.getId());
    }

    public ArrayList<Enrollment> getEnrollmentsByStudent(int studentId)
            throws EntityNotFoundException {

        studentService.findStudentById(studentId);

        ArrayList<Enrollment> result = new ArrayList<>();

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }

        return result;
    }

    public void updateEnrollmentStatus(int enrollmentId, String status)
            throws EntityNotFoundException {

        Enrollment enrollment = null;

        for (Enrollment e : enrollments) {
            if (e.getId() == enrollmentId) {
                enrollment = e;
                break;
            }
        }

        if (enrollment == null) {
            throw new EntityNotFoundException(
                    "Enrollment not found: " + enrollmentId
            );
        }

        if (!status.equals("COMPLETED") && !status.equals("CANCELLED")) {
            throw new IllegalArgumentException("Invalid enrollment status.");
        }

        enrollment.setStatus(status);
        System.out.println("Enrollment status updated.");
    }
}
