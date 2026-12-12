package ru.itis.course.internal.infrastructure.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itis.course.api.CourseApi;
import ru.itis.course.api.CourseInfo;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseApi courseApi;

    public CourseController(CourseApi courseApi) {
        this.courseApi = courseApi;
    }

    @GetMapping
    public List<CourseInfo> getCourses() {
        return courseApi.getCourses();
    }

    @GetMapping("/{id}")
    public CourseInfo getCourse(@PathVariable("id") Long id) {
        return courseApi.getCourse(id);
    }
}
