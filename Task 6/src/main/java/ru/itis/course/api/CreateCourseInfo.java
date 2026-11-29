package ru.itis.course.api;

import java.util.ArrayList;
import java.util.List;

public class CreateCourseInfo {

    private final String title;
    private final String description;
    private final Double price;
    private final List<CreateLessonInfo> lessons;

    public CreateCourseInfo(String title, String description, Double price, List<CreateLessonInfo> lessons) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.lessons = new ArrayList<>(lessons);
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrice() {
        return price;
    }

    public List<CreateLessonInfo> getLessons() {
        return lessons;
    }
}
