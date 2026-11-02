package ru.itis.studycenter.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.itis.course.CourseApi;
import ru.itis.course.CourseInfo;
import ru.itis.studycenter.config.ApplicationConfig;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(ApplicationConfig.class)) {

            CourseApi courseApi = context.getBean(CourseApi.class);

            List<CourseInfo> courses = courseApi.getCourses();
            System.out.println("Все курсы:");
            courses.forEach(System.out::println);

            if (!courses.isEmpty()) {
                CourseInfo first = courses.get(0);
                System.out.println();
                System.out.println("Курс по id " + first.getId() + ": " + courseApi.getCourse(first.getId()));
            }
        }
    }
}
