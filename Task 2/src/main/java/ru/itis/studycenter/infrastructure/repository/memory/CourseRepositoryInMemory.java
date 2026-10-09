package ru.itis.studycenter.infrastructure.repository.memory;

import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.repository.CourseRepository;

import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryInMemory implements CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepositoryInMemory() {
        courses.add(new Course(1L, "Java с нуля", "Синтаксис, ООП, коллекции", 25_000));
        courses.add(new Course(2L, "Spring Framework", "IoC, DI, Spring JDBC", 30_000));
        courses.add(new Course(3L, "Базы данных", "SQL, PostgreSQL, JDBC", 20_000));
        courses.add(new Course(4L, "Архитектура приложений", "Слои, SOLID, паттерны", 35_000));
    }

    @Override
    public List<Course> findAll() {
        return courses;
    }

    @Override
    public Course findById(Long id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }

        return null;
    }
}
