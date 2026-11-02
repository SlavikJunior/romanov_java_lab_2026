package ru.itis.studycenter.studyplan;

import java.util.List;

/**
 * Публичный API модуля планов обучения.
 */
public interface StudyPlanApi {

    List<StudyPlanItemInfo> getStudyPlan(String email);

    void addCourseToStudyPlan(String email, Long courseId);
}
