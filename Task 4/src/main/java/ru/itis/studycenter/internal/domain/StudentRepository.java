package ru.itis.studycenter.internal.domain;

import java.util.Optional;

public interface StudentRepository {

    Optional<Student> findByEmail(String email);
}
