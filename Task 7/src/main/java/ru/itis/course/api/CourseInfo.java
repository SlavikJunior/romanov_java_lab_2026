package ru.itis.course.api;

import java.util.List;

public class CourseInfo {

    private final Long id;
    private final String title;
    private final String description;
    private final double price;
    private final List<LessonInfo> lessons;

    public CourseInfo(Long id, String title, String description, double price, List<LessonInfo> lessons) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.lessons = lessons;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public List<LessonInfo> getLessons() {
        return lessons;
    }

    @Override
    public String toString() {
        return "CourseInfo{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", lessons=" + lessons +
                '}';
    }
}
