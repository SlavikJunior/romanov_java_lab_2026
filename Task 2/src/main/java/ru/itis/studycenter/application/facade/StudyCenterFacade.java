package ru.itis.studycenter.application.facade;

import ru.itis.studycenter.application.usecase.AddCourseToStudyPlanUseCase;
import ru.itis.studycenter.application.usecase.GetAllCoursesUseCase;
import ru.itis.studycenter.application.usecase.GetStudentByEmailUseCase;
import ru.itis.studycenter.application.usecase.GetStudyPlanUseCase;
import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.model.StudyPlan;

import java.util.List;

/**
 * Фасад прикладного слоя: единственная точка входа для слоя представления.
 */
public class StudyCenterFacade {

    private final GetStudentByEmailUseCase getStudentByEmail;
    private final GetAllCoursesUseCase getAllCourses;
    private final GetStudyPlanUseCase getStudyPlan;
    private final AddCourseToStudyPlanUseCase addCourseToStudyPlan;

    public StudyCenterFacade(GetStudentByEmailUseCase getStudentByEmail,
                             GetAllCoursesUseCase getAllCourses,
                             GetStudyPlanUseCase getStudyPlan,
                             AddCourseToStudyPlanUseCase addCourseToStudyPlan) {
        this.getStudentByEmail = getStudentByEmail;
        this.getAllCourses = getAllCourses;
        this.getStudyPlan = getStudyPlan;
        this.addCourseToStudyPlan = addCourseToStudyPlan;
    }

    public Student getStudent(String email) {
        return getStudentByEmail.execute(email);
    }

    public List<Course> getAllCourses() {
        return getAllCourses.execute();
    }

    public StudyPlan getStudyPlan(Student student) {
        return getStudyPlan.execute(student);
    }

    public StudyPlan addCourseToStudyPlan(Student student, Course course) {
        return addCourseToStudyPlan.execute(student, course);
    }
}
