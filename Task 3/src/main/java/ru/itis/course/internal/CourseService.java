package ru.itis.course.internal;

import org.springframework.stereotype.Component;
import ru.itis.course.CourseApi;
import ru.itis.course.CourseInfo;
import ru.itis.course.internal.domain.Course;
import ru.itis.course.internal.domain.CourseRepository;

import java.util.List;

@Component
public class CourseService implements CourseApi {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<CourseInfo> getCourses() {
        return courseRepository.findAll().stream().map(this::toCourseInfo).toList();
    }

    @Override
    public CourseInfo getCourse(Long id) {
        Course course = courseRepository.findById(id);

        if (course == null) {
            throw new IllegalArgumentException("Курс с id = " + id + " не найден");
        }

        return toCourseInfo(course);
    }

    private CourseInfo toCourseInfo(Course course) {
        return new CourseInfo(course.getId(), course.getTitle(),
                course.getDescription(), course.getPrice());
    }
}
