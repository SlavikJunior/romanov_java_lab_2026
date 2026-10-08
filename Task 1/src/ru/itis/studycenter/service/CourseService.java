package ru.itis.studycenter.service;

import ru.itis.studycenter.entities.Course;
import ru.itis.studycenter.repository.CourseRepository;

import java.util.List;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Id курса не может быть null");
        }

        Course course = courseRepository.findById(id);

        if (course == null) {
            throw new IllegalArgumentException("Курс с id " + id + " не найден");
        }

        return course;
    }
}
