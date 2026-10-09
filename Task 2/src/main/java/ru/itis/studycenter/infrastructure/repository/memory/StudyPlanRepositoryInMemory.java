package ru.itis.studycenter.infrastructure.repository.memory;

import ru.itis.studycenter.domain.model.StudyPlan;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

import java.util.ArrayList;
import java.util.List;

public class StudyPlanRepositoryInMemory implements StudyPlanRepository {

    private final List<StudyPlan> plans = new ArrayList<>();

    @Override
    public StudyPlan findByStudentEmail(String email) {
        for (StudyPlan plan : plans) {
            if (plan.getStudent().getEmail().equals(email)) {
                return plan;
            }
        }

        return null;
    }

    @Override
    public void save(StudyPlan studyPlan) {
        StudyPlan existing = findByStudentEmail(studyPlan.getStudent().getEmail());

        // в памяти план хранится по ссылке, поэтому достаточно заменить запись,
        // чтобы не дублировать план при каждом добавлении курса
        if (existing != null) {
            plans.remove(existing);
        }

        plans.add(studyPlan);
    }
}
