package ru.itis.course.internal.domain;

import java.util.List;

public interface CourseRepository {

    List<Course> findAll();

    Course findById(Long id);
}
