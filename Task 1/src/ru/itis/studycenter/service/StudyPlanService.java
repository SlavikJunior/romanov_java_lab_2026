package ru.itis.studycenter.service;

import ru.itis.studycenter.entities.Course;
import ru.itis.studycenter.entities.Student;
import ru.itis.studycenter.entities.StudyPlan;
import ru.itis.studycenter.repository.StudyPlanRepository;

public class StudyPlanService {

    private final StudyPlanRepository studyPlanRepository;

    public StudyPlanService(StudyPlanRepository studyPlanRepository) {
        this.studyPlanRepository = studyPlanRepository;
    }

    public StudyPlan getStudyPlan(Student student) {
        StudyPlan plan = studyPlanRepository.findByStudentEmail(student.getEmail());

        if (plan == null) {
            plan = new StudyPlan(student);
            studyPlanRepository.save(plan);
        }

        return plan;
    }

    public StudyPlan addCourseToStudyPlan(Student student, Course course) {
        if (student == null) {
            throw new RuntimeException("Студент не может быть null");
        }

        if (course == null) {
            throw new RuntimeException("Курс не может быть null");
        }

        StudyPlan plan = getStudyPlan(student);

        if (plan.containsCourse(course)) {
            throw new RuntimeException("Курс \"" + course.getTitle() + "\" уже есть в плане обучения");
        }

        plan.addCourse(course);
        studyPlanRepository.save(plan);

        return plan;
    }
}
