package ru.itis.studycenter.application.usecase;

import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.model.StudyPlan;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

/**
 * Сценарий использования: студент выбирает курс и добавляет его в план обучения.
 * План при необходимости создается неявно.
 */
public class AddCourseToStudyPlanUseCase {

    private final StudyPlanRepository studyPlanRepository;

    public AddCourseToStudyPlanUseCase(StudyPlanRepository studyPlanRepository) {
        this.studyPlanRepository = studyPlanRepository;
    }

    public StudyPlan execute(Student student, Course course) {
        if (student == null) {
            throw new RuntimeException("Студент не может быть null");
        }

        if (course == null) {
            throw new RuntimeException("Курс не может быть null");
        }

        StudyPlan plan = studyPlanRepository.findByStudentEmail(student.getEmail());

        if (plan == null) {
            plan = new StudyPlan(student);
        }

        if (plan.containsCourse(course)) {
            throw new RuntimeException("Курс \"" + course.getTitle() + "\" уже есть в плане обучения");
        }

        plan.addCourse(course);
        studyPlanRepository.save(plan);

        // возвращаем план из хранилища, чтобы клиент видел именно сохраненное состояние
        return studyPlanRepository.findByStudentEmail(student.getEmail());
    }
}
