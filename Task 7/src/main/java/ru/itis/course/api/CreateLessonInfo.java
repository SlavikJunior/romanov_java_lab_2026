package ru.itis.course.api;

public class CreateLessonInfo {

    private String title;
    private String videoUrl;

    public CreateLessonInfo() {
        // конструктор для десериализации JSON
    }

    public CreateLessonInfo(String title, String videoUrl) {
        this.title = title;
        this.videoUrl = videoUrl;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }
}
