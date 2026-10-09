package ru.itis.studycenter.domain.repository;

import ru.itis.studycenter.domain.model.StudyPlan;

public interface StudyPlanRepository {

    StudyPlan findByStudentEmail(String email);

    /**
     * Сохраняет план целиком: план — это агрегат, поэтому при сохранении
     * актуальным считается именно переданное состояние.
     */
    void save(StudyPlan studyPlan);
}
