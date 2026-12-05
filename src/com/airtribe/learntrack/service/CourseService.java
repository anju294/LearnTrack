
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class CourseService {

    private final ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(String name, String description, int duration) {

        Course course = new Course(
                IdGenerator.getNextCourseId(),
                name,
                description,
                duration
        );

        courses.add(course);
        System.out.println("Course added successfully. ID: " + course.getId());
    }

    public ArrayList<Course> listCourses() {
        return courses;
    }

    public Course findCourseById(int id)
            throws EntityNotFoundException {

        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }

        throw new EntityNotFoundException(
                "Course not found with ID: " + id
        );
    }

    public void updateCourseStatus(int id, boolean active)
            throws EntityNotFoundException {

        Course course = findCourseById(id);
        course.setActive(active);

        System.out.println("Course status updated.");
    }
}
