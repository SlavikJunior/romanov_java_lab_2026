package ru.itis.course.api;

import java.util.List;

/**
 * CourseAPI: создание курса, получение всех курсов и курса по id.
 */
public interface CourseApi {

    CourseInfo createCourse(CreateCourseInfo course);

    List<CourseInfo> getCourses();

    CourseInfo getCourse(Long id);
}
