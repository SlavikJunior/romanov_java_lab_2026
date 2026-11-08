package ru.itis.studycenter.internal.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * План обучения студента — набор курсов, которые студент выбрал.
 */
public class StudyPlan {

    private final Student student;
    private final LocalDate createdAt;
    private final List<Course> courses;

    public StudyPlan(Student student) {
        this(student, LocalDate.now(), new ArrayList<>());
    }

    public StudyPlan(Student student, LocalDate createdAt, List<Course> courses) {
        this.student = student;
        this.createdAt = createdAt;
        this.courses = new ArrayList<>(courses);
    }

    public Student getStudent() {
        return student;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public boolean containsCourse(Course course) {
        return courses.contains(course);
    }

    public void addCourse(Course course) {
        if (course == null) {
            throw new RuntimeException("Нельзя добавить null-курс в план обучения");
        }
        courses.add(course);
    }

    @Override
    public String toString() {
        return "StudyPlan{" +
                "studentEmail='" + student.getEmail() + '\'' +
                ", createdAt=" + createdAt +
                ", courses=" + courses +
                '}';
    }
}
