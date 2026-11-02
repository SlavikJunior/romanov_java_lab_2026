package ru.itis.studycenter.studyplan;

import java.time.LocalDate;

public class StudyPlanItemInfo {

    private final Long courseId;
    private final String title;
    private final double price;
    private final LocalDate addedAt;

    public StudyPlanItemInfo(Long courseId, String title, double price, LocalDate addedAt) {
        this.courseId = courseId;
        this.title = title;
        this.price = price;
        this.addedAt = addedAt;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public LocalDate getAddedAt() {
        return addedAt;
    }

    @Override
    public String toString() {
        return "StudyPlanItemInfo{" +
                "courseId=" + courseId +
                ", title='" + title + '\'' +
                ", price=" + price +
                ", addedAt=" + addedAt +
                '}';
    }
}
