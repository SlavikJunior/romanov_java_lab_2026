package ru.itis.course.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.itis.course.api.CourseApi;
import ru.itis.course.api.CourseInfo;
import ru.itis.course.api.CreateCourseInfo;
import ru.itis.course.config.ApplicationConfig;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);

        CourseApi courseApi = context.getBean(CourseApi.class);

        CourseInfo java = courseApi.createCourse(new CreateCourseInfo(
                "Java с нуля", "Синтаксис, ООП, коллекции", 25_000.0));
        CourseInfo spring = courseApi.createCourse(new CreateCourseInfo(
                "Spring Framework", "IoC, DI, Spring JDBC", 30_000.0));

        System.out.println("Создан курс: " + java);
        System.out.println("Создан курс: " + spring);
        System.out.println();

        System.out.println("Все курсы:");
        courseApi.getCourses().forEach(System.out::println);
        System.out.println();

        System.out.println("Курс по id " + java.getId() + ": " + courseApi.getCourse(java.getId()));

        ((AnnotationConfigApplicationContext) context).close();
    }
}
