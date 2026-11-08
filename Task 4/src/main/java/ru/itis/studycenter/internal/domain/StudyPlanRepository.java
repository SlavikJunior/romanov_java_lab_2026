package ru.itis.studycenter.internal.domain;

import java.util.Optional;

public interface StudyPlanRepository {

    Optional<StudyPlan> findByStudentEmail(String email);

    void save(StudyPlan studyPlan);
}
