package ru.itis.course.internal.infrastructure.web;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.itis.course.api.CourseApi;
import ru.itis.course.api.CourseInfo;
import ru.itis.course.api.CreateCourseInfo;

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

    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    public CourseInfo addCourse(@RequestBody CreateCourseInfo createCourseInfo) {
        return courseApi.createCourse(createCourseInfo);
    }

    @GetMapping("/{course-id}")
    public CourseInfo getCourse(@PathVariable("course-id") Long courseId) {
        return courseApi.getCourse(courseId);
    }
}
