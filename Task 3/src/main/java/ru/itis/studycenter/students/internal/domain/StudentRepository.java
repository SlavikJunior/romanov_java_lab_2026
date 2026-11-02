package ru.itis.studycenter.students.internal.domain;

public interface StudentRepository {

    Student findByEmail(String email);
}
