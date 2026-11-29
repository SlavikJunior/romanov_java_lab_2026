package ru.itis.course.api;

public class CreateLessonInfo {

    private final String title;
    private final String videoUrl;

    public CreateLessonInfo(String title, String videoUrl) {
        this.title = title;
        this.videoUrl = videoUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getVideoUrl() {
        return videoUrl;
    }
}
