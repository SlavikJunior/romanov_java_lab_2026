package ru.itis.course.api;

import java.util.List;

/**
 * CourseAPI: курс и его уроки.
 */
public interface CourseApi {

    CourseInfo createCourse(CreateCourseInfo course);

    List<CourseInfo> getCourses();

    CourseInfo getCourse(Long id);
}
