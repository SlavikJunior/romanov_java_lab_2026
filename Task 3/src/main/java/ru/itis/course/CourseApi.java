package ru.itis.course;

import java.util.List;

/**
 * Публичный API модуля каталога курсов.
 */
public interface CourseApi {

    List<CourseInfo> getCourses();

    CourseInfo getCourse(Long id);
}
