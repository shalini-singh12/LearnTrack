package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import java.util.ArrayList;

public class CourseService {

    private final ArrayList<Course> courses = new ArrayList<>();

    // This method add a Course object that already exists
    public Course addCourse(Course course) {
        if (course == null) {
            throw new InvalidInputException("Course cannot be empty.");
        }
        courses.add(course);
        return course;
    }

    // This build the Course from raw details, and generate its ID here
    public Course addCourse(String courseName, String description, int durationInWeeks) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new InvalidInputException("Course name cannot be empty.");
        }
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Course duration must be greater than 0 weeks.");
        }
        Course course = new Course(IdGenerator.getNextCourseId(), courseName, description, durationInWeeks, true);
        return addCourse(course);
    }

    public Course findCourseById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course", id);
    }

    public ArrayList<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    public void activateCourse(int id) {
        findCourseById(id).setActive(true);
    }

    public void deactivateCourse(int id) {
        findCourseById(id).setActive(false);
    }
}