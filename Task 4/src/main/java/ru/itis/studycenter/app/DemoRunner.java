package ru.itis.studycenter.app;

import org.springframework.stereotype.Component;
import ru.itis.studycenter.api.CourseInfo;
import ru.itis.studycenter.api.CreateCourseInfo;
import ru.itis.studycenter.api.StudyCenterApi;

import java.util.List;

/**
 * Демонстрационный сценарий для проверки Spring-конфигурации.
 * Main только запускает приложение, логика сценария находится здесь.
 */
@Component
public class DemoRunner {

    private final StudyCenterApi studyCenterApi;

    public DemoRunner(StudyCenterApi studyCenterApi) {
        this.studyCenterApi = studyCenterApi;
    }

    public void run() {
        if (studyCenterApi.getCourses().isEmpty()) {
            studyCenterApi.createCourse(new CreateCourseInfo(
                    "Java с нуля", "Синтаксис, ООП, коллекции", 25_000.0));
            studyCenterApi.createCourse(new CreateCourseInfo(
                    "Spring Framework", "IoC, DI, Spring JDBC", 30_000.0));
        }

        System.out.println("Все курсы:");
        studyCenterApi.getCourses().forEach(System.out::println);

        CourseInfo course = studyCenterApi.getCourses().get(0);
        System.out.println();
        System.out.println("Курс по id " + course.getId() + ": " + studyCenterApi.getCourse(course.getId()));

        System.out.println();
        System.out.println("Студент: " + studyCenterApi.getStudent("student@gmail.com"));

        List<CourseInfo> currentPlan = studyCenterApi.getStudyPlan("student@gmail.com");
        for (CourseInfo courseToAdd : studyCenterApi.getCourses()) {
            boolean alreadyInPlan = currentPlan.stream()
                    .anyMatch(planCourse -> planCourse.getId().equals(courseToAdd.getId()));

            if (!alreadyInPlan) {
                studyCenterApi.addCourseToStudyPlan("student@gmail.com", courseToAdd.getId());
            }
        }

        System.out.println();
        System.out.println("План обучения student@gmail.com:");
        studyCenterApi.getStudyPlan("student@gmail.com").forEach(System.out::println);
    }
}
