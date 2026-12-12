package ru.itis.course.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.itis.course.api.CourseApi;
import ru.itis.course.api.CourseInfo;
import ru.itis.course.api.CreateCourseInfo;
import ru.itis.course.api.CreateLessonInfo;
import ru.itis.course.config.ApplicationConfig;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(ApplicationConfig.class)) {

            CourseApi courseApi = context.getBean(CourseApi.class);

            CourseInfo created = courseApi.createCourse(new CreateCourseInfo(
                    "Java с нуля",
                    "Синтаксис, ООП, коллекции",
                    25_000.0,
                    List.of(
                            new CreateLessonInfo("Введение", "https://course.ru/java/lesson-1"),
                            new CreateLessonInfo("Классы и объекты", "https://course.ru/java/lesson-2"),
                            new CreateLessonInfo("Коллекции", "https://course.ru/java/lesson-3"))));

            System.out.println("Создан курс: " + created);
            System.out.println();

            System.out.println("Все курсы:");
            courseApi.getCourses().forEach(System.out::println);
            System.out.println();

            System.out.println("Курс по id " + created.getId() + ":");
            System.out.println(courseApi.getCourse(created.getId()));
        }
    }
}
