package ru.itis.studycenter.presentation.console;

import org.springframework.stereotype.Component;
import ru.itis.course.CourseApi;
import ru.itis.course.CourseInfo;
import ru.itis.studycenter.students.StudentApi;
import ru.itis.studycenter.students.StudentInfo;
import ru.itis.studycenter.studyplan.StudyPlanApi;

import java.util.List;
import java.util.Scanner;

@Component
public class ConsoleApplication {

    private final CourseApi courseApi;
    private final StudentApi studentApi;
    private final StudyPlanApi studyPlanApi;

    public ConsoleApplication(CourseApi courseApi, StudentApi studentApi, StudyPlanApi studyPlanApi) {
        this.courseApi = courseApi;
        this.studentApi = studentApi;
        this.studyPlanApi = studyPlanApi;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите свой email:");
        String email = scanner.nextLine();

        StudentInfo student;

        try {
            student = studentApi.getStudent(email);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            return;
        }

        System.out.println("Здравствуйте, " + student.getFirstName() + " " + student.getLastName() + "!");

        while (true) {
            System.out.println();
            System.out.println("Ваш план обучения:");
            System.out.println(studyPlanApi.getStudyPlan(email));

            System.out.println();
            System.out.println("Доступные курсы:");
            List<CourseInfo> courses = courseApi.getCourses();
            for (int i = 0; i < courses.size(); i++) {
                System.out.println((i + 1) + ". " + courses.get(i).getTitle()
                        + " — " + courses.get(i).getPrice() + " руб.");
            }
            System.out.println("0. Выйти");
            System.out.println("Введите номер курса, который хотите добавить в план обучения:");

            String input = scanner.nextLine().trim();

            if ("0".equals(input)) {
                System.out.println("До новых встреч!");
                return;
            }

            try {
                int courseNumber = Integer.parseInt(input);

                if (courseNumber < 1 || courseNumber > courses.size()) {
                    System.out.println("Курса с таким номером нет");
                    continue;
                }

                studyPlanApi.addCourseToStudyPlan(email, courses.get(courseNumber - 1).getId());
                System.out.println("Курс добавлен в план обучения");
            } catch (NumberFormatException e) {
                System.out.println("Введите номер курса числом");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
