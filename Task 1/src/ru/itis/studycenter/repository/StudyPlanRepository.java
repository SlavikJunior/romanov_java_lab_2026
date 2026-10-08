package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.StudyPlan;

public interface StudyPlanRepository {

    StudyPlan findByStudentEmail(String email);

    /**
     * Сохраняет план целиком: план — это агрегат, поэтому при сохранении
     * актуальным считается именно переданное состояние.
     */
    void save(StudyPlan studyPlan);
}
