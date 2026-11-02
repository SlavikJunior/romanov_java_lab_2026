package ru.itis.studycenter.studyplan.internal.domain;

import java.util.List;

public interface StudyPlanRepository {

    List<StudyPlanItem> findByStudentEmail(String email);

    void save(String studentEmail, Long courseId);
}
