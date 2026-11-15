package ru.itis.course.internal.domain;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {

    List<Course> findAll();

    Optional<Course> findById(Long id);

    /**
     * Сохраняет курс и проставляет ему сгенерированный базой идентификатор.
     */
    void save(Course course);
}
