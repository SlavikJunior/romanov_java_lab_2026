package ru.itis.studycenter.studyplan.internal;

import org.springframework.stereotype.Component;
import ru.itis.course.CourseApi;
import ru.itis.course.CourseInfo;
import ru.itis.studycenter.students.StudentApi;
import ru.itis.studycenter.studyplan.StudyPlanApi;
import ru.itis.studycenter.studyplan.StudyPlanItemInfo;
import ru.itis.studycenter.studyplan.internal.domain.StudyPlanItem;
import ru.itis.studycenter.studyplan.internal.domain.StudyPlanRepository;

import java.util.List;

/**
 * Модуль планов обучения знает про другие области только через их публичные API.
 */
@Component
public class StudyPlanService implements StudyPlanApi {

    private final StudyPlanRepository studyPlanRepository;
    private final CourseApi courseApi;
    private final StudentApi studentApi;

    public StudyPlanService(StudyPlanRepository studyPlanRepository,
                            CourseApi courseApi,
                            StudentApi studentApi) {
        this.studyPlanRepository = studyPlanRepository;
        this.courseApi = courseApi;
        this.studentApi = studentApi;
    }

    @Override
    public List<StudyPlanItemInfo> getStudyPlan(String email) {
        studentApi.getStudent(email);

        return studyPlanRepository.findByStudentEmail(email).stream()
                .map(this::toItemInfo)
                .toList();
    }

    @Override
    public void addCourseToStudyPlan(String email, Long courseId) {
        studentApi.getStudent(email);
        CourseInfo course = courseApi.getCourse(courseId);

        boolean alreadyInPlan = studyPlanRepository.findByStudentEmail(email).stream()
                .anyMatch(item -> item.getCourseId().equals(courseId));

        if (alreadyInPlan) {
            throw new IllegalStateException("Курс \"" + course.getTitle() + "\" уже есть в плане обучения");
        }

        studyPlanRepository.save(email, courseId);
    }

    private StudyPlanItemInfo toItemInfo(StudyPlanItem item) {
        CourseInfo course = courseApi.getCourse(item.getCourseId());

        return new StudyPlanItemInfo(course.getId(), course.getTitle(), course.getPrice(), item.getAddedAt());
    }
}
