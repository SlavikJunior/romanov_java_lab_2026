package ru.itis.studycenter.api;

import java.util.List;

/**
 * Публичный API модуля учебного центра.
 */
public interface StudyCenterApi {

    CourseInfo createCourse(CreateCourseInfo course);

    List<CourseInfo> getCourses();

    CourseInfo getCourse(Long id);

    StudentInfo getStudent(String email);

    List<CourseInfo> getStudyPlan(String email);

    void addCourseToStudyPlan(String studentEmail, Long courseId);
}
