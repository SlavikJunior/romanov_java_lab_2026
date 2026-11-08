package ru.itis.studycenter.internal.domain;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {

    List<Course> findAll();

    /**
     * Optional заставляет вызывающий код явно обработать отсутствие курса,
     * вместо того чтобы получить null и упасть с NullPointerException.
     */
    Optional<Course> findById(Long id);

    /**
     * Сохраняет курс и проставляет ему сгенерированный базой идентификатор.
     */
    void save(Course course);
}
