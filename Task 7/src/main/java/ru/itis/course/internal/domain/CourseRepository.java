package ru.itis.course.internal.domain;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA сам реализует CRUD: findAll, findById, save и другие.
 */
public interface CourseRepository extends JpaRepository<Course, Long> {

}
