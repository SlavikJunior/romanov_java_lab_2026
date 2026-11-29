package ru.itis.course.internal.infrastructure.database.jpa;

import jakarta.persistence.EntityManager;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.course.internal.domain.Course;
import ru.itis.course.internal.domain.CourseRepository;

import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepositoryJpaImpl implements CourseRepository {

    //language=JPQL
    private static final String FIND_ALL = "select distinct course from Course course left join fetch course.lessons";

    private final EntityManager entityManager;

    public CourseRepositoryJpaImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Course> findAll() {
        return entityManager.createQuery(FIND_ALL, Course.class).getResultList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Course> findById(Long id) {
        Course course = entityManager.find(Course.class, id);

        if (course != null) {
            // find() не подгружает lazy-коллекцию, поэтому инициализируем ее
            // внутри транзакции, пока EntityManager еще открыт.
            Hibernate.initialize(course.getLessons());
        }

        return Optional.ofNullable(course);
    }

    @Override
    @Transactional
    public void save(Course course) {
        entityManager.persist(course);
    }
}
