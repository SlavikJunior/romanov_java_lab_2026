package ru.itis.studycenter.studyplan.internal.domain;

import java.time.LocalDate;

/**
 * Курс в плане обучения конкретного студента.
 */
public class StudyPlanItem {

    private final Long courseId;
    private final LocalDate addedAt;

    public StudyPlanItem(Long courseId, LocalDate addedAt) {
        this.courseId = courseId;
        this.addedAt = addedAt;
    }

    public Long getCourseId() {
        return courseId;
    }

    public LocalDate getAddedAt() {
        return addedAt;
    }
}
