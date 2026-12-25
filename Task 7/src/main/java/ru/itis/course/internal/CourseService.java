package ru.itis.course.internal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.course.api.CourseApi;
import ru.itis.course.api.CourseInfo;
import ru.itis.course.api.CreateCourseInfo;
import ru.itis.course.api.LessonInfo;
import ru.itis.course.internal.domain.Course;
import ru.itis.course.internal.domain.CourseRepository;
import ru.itis.course.internal.domain.Lesson;
import ru.itis.course.internal.exceptions.CourseNotFoundException;

import java.util.Comparator;
import java.util.List;

@Service
public class CourseService implements CourseApi {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public CourseInfo createCourse(CreateCourseInfo course) {
        if (course.getTitle() == null || course.getTitle().isBlank()) {
            throw new IllegalArgumentException("Название курса не может быть пустым");
        }

        if (course.getPrice() == null || course.getPrice() < 0) {
            throw new IllegalArgumentException("Цена курса должна быть неотрицательной");
        }

        Course newCourse = new Course(course.getTitle(), course.getDescription(), course.getPrice());

        course.getLessons().forEach(lessonInfo -> newCourse.addLesson(
                new Lesson(lessonInfo.getTitle(), lessonInfo.getVideoUrl())));

        courseRepository.save(newCourse);

        return toCourseInfo(newCourse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseInfo> getCourses() {
        return courseRepository.findAll().stream().map(this::toCourseInfo).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CourseInfo getCourse(Long id) {
        Course course = courseRepository.findById(id).orElseThrow(CourseNotFoundException::new);

        return toCourseInfo(course);
    }

    private CourseInfo toCourseInfo(Course course) {
        List<LessonInfo> lessons = course.getLessons().stream()
                .sorted(Comparator.comparing(Lesson::getId))
                .map(lesson -> new LessonInfo(lesson.getId(), lesson.getTitle(), lesson.getVideoUrl()))
                .toList();

        return new CourseInfo(course.getId(), course.getTitle(), course.getDescription(),
                course.getPrice(), lessons);
    }
}
