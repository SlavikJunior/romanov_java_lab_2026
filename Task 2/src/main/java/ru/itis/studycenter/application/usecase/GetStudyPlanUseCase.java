package ru.itis.studycenter.application.usecase;

import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.model.StudyPlan;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

public class GetStudyPlanUseCase {

    private final StudyPlanRepository studyPlanRepository;

    public GetStudyPlanUseCase(StudyPlanRepository studyPlanRepository) {
        this.studyPlanRepository = studyPlanRepository;
    }

    public StudyPlan execute(Student student) {
        StudyPlan plan = studyPlanRepository.findByStudentEmail(student.getEmail());

        if (plan == null) {
            plan = new StudyPlan(student);
        }

        return plan;
    }
}
