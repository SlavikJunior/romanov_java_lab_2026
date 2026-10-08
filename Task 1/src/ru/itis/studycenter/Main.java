package ru.itis.studycenter;

import ru.itis.studycenter.repository.CourseRepository;
import ru.itis.studycenter.repository.CourseRepositoryInMemoryImpl;
import ru.itis.studycenter.repository.StudentRepository;
import ru.itis.studycenter.repository.StudentRepositoryInMemoryImpl;
import ru.itis.studycenter.repository.StudyPlanRepository;
import ru.itis.studycenter.repository.StudyPlanRepositoryInMemoryImpl;
import ru.itis.studycenter.service.AddCourseToStudyPlanUseCase;
import ru.itis.studycenter.service.CourseService;
import ru.itis.studycenter.service.StudentService;
import ru.itis.studycenter.service.StudyPlanService;
import ru.itis.studycenter.view.ConsoleView;

public class Main {

    public static void main(String[] args) {
        CourseRepository courseRepository = new CourseRepositoryInMemoryImpl();
        StudentRepository studentRepository = new StudentRepositoryInMemoryImpl();
        StudyPlanRepository studyPlanRepository = new StudyPlanRepositoryInMemoryImpl();

        AddCourseToStudyPlanUseCase useCase = new AddCourseToStudyPlanUseCase(
                new StudyPlanService(studyPlanRepository),
                new CourseService(courseRepository),
                new StudentService(studentRepository));

        ConsoleView consoleView = new ConsoleView(useCase);
        consoleView.run();
    }
}
