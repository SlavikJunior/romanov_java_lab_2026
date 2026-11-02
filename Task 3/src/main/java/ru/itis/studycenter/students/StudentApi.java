package ru.itis.studycenter.students;

/**
 * Публичный API модуля студентов.
 */
public interface StudentApi {

    StudentInfo getStudent(String email);
}
