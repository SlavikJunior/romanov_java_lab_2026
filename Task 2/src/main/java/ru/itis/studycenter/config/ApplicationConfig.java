package ru.itis.studycenter.config;

import ru.itis.studycenter.application.facade.StudyCenterFacade;
import ru.itis.studycenter.application.usecase.AddCourseToStudyPlanUseCase;
import ru.itis.studycenter.application.usecase.GetAllCoursesUseCase;
import ru.itis.studycenter.application.usecase.GetStudentByEmailUseCase;
import ru.itis.studycenter.application.usecase.GetStudyPlanUseCase;
import ru.itis.studycenter.domain.repository.CourseRepository;
import ru.itis.studycenter.domain.repository.StudentRepository;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;
import ru.itis.studycenter.infrastructure.repository.db.StudyPlanRepositoryH2;
import ru.itis.studycenter.infrastructure.repository.memory.CourseRepositoryInMemory;
import ru.itis.studycenter.infrastructure.repository.memory.StudentRepositoryInMemory;
import ru.itis.studycenter.presentation.console.ConsoleApplication;
import ru.itis.studycenter.util.DatabaseInitializer;

import java.sql.Connection;

/**
 * Связывание компонентов приложения (IoC вручную, как в уроке Lesson_02).
 */
public class ApplicationConfig {

    public ConsoleApplication build() {
        Connection connection = DatabaseInitializer.connect();

        StudentRepository studentRepository = new StudentRepositoryInMemory();
        CourseRepository courseRepository = new CourseRepositoryInMemory();
        StudyPlanRepository studyPlanRepository = new StudyPlanRepositoryH2(connection, studentRepository);

        StudyCenterFacade facade = new StudyCenterFacade(
                new GetStudentByEmailUseCase(studentRepository),
                new GetAllCoursesUseCase(courseRepository),
                new GetStudyPlanUseCase(studyPlanRepository),
                new AddCourseToStudyPlanUseCase(studyPlanRepository));

        return new ConsoleApplication(facade);
    }
}
