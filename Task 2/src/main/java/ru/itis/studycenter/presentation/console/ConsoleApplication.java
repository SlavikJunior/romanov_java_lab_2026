package ru.itis.studycenter.presentation.console;

import ru.itis.studycenter.application.facade.StudyCenterFacade;
import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.Student;

import java.util.List;
import java.util.Scanner;

public class ConsoleApplication {

    private final StudyCenterFacade facade;

    public ConsoleApplication(StudyCenterFacade facade) {
        this.facade = facade;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите свой email:");
        String email = scanner.nextLine();

        Student student;

        try {
            student = facade.getStudent(email);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            return;
        }

        System.out.println("Здравствуйте, " + student.getFirstName() + " " + student.getLastName() + "!");

        while (true) {
            System.out.println();
            System.out.println("Ваш план обучения:");
            System.out.println(facade.getStudyPlan(student).getCourses());

            System.out.println();
            System.out.println("Доступные курсы:");
            List<Course> courses = facade.getAllCourses();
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

                facade.addCourseToStudyPlan(student, courses.get(courseNumber - 1));
                System.out.println("Курс добавлен в план обучения");
            } catch (NumberFormatException e) {
                System.out.println("Введите номер курса числом");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
