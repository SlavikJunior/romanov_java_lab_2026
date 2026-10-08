package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.Student;

public interface StudentRepository {

    Student findByEmail(String email);
}
