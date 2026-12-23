package ru.itis.course.api;

import java.util.ArrayList;
import java.util.List;

public class CreateCourseInfo {

    private String title;
    private String description;
    private Double price;
    private List<CreateLessonInfo> lessons = new ArrayList<>();

    public CreateCourseInfo() {
        // конструктор для десериализации JSON
    }

    public CreateCourseInfo(String title, String description, Double price, List<CreateLessonInfo> lessons) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.lessons = lessons == null ? new ArrayList<>() : new ArrayList<>(lessons);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public List<CreateLessonInfo> getLessons() {
        return lessons;
    }

    public void setLessons(List<CreateLessonInfo> lessons) {
        this.lessons = lessons == null ? new ArrayList<>() : new ArrayList<>(lessons);
    }
}
