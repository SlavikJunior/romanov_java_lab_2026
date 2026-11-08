package ru.itis.studycenter.api;

public class CreateCourseInfo {

    private final String title;
    private final String description;
    private final Double price;

    public CreateCourseInfo(String title, String description, Double price) {
        this.title = title;
        this.description = description;
        this.price = price;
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
}
