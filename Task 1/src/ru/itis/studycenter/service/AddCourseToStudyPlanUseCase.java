package ru.itis.studycenter.service;

import ru.itis.studycenter.entities.Course;
import ru.itis.studycenter.entities.Student;
import ru.itis.studycenter.entities.StudyPlan;

import java.util.List;

/**
 * Сценарий использования: студент выбирает курс и добавляет его в план обучения.
 * Use case получает сервисы через конструктор и не создает репозитории сам.
 */
public class AddCourseToStudyPlanUseCase {

    private final StudyPlanService studyPlanService;
    private final CourseService courseService;
    private final StudentService studentService;

    public AddCourseToStudyPlanUseCase(StudyPlanService studyPlanService,
                                       CourseService courseService,
                                       StudentService studentService) {
        this.studyPlanService = studyPlanService;
        this.courseService = courseService;
        this.studentService = studentService;
    }

    public Student getStudent(String email) {
        return studentService.getStudentByEmail(email);
    }

    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    public StudyPlan getStudyPlan(Student student) {
        return studyPlanService.getStudyPlan(student);
    }

    public StudyPlan addCourseToStudyPlan(Student student, Long courseId) {
        // Проверка существования курса находится в сервисном слое, а не во view.
        Course course = courseService.getCourseById(courseId);

        return studyPlanService.addCourseToStudyPlan(student, course);
    }
}
