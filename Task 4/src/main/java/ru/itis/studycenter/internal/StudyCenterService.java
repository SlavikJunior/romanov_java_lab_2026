package ru.itis.studycenter.internal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.itis.studycenter.api.CourseInfo;
import ru.itis.studycenter.api.CreateCourseInfo;
import ru.itis.studycenter.api.StudentInfo;
import ru.itis.studycenter.api.StudyCenterApi;
import ru.itis.studycenter.internal.domain.Course;
import ru.itis.studycenter.internal.domain.CourseRepository;
import ru.itis.studycenter.internal.domain.Student;
import ru.itis.studycenter.internal.domain.StudentRepository;
import ru.itis.studycenter.internal.domain.StudyPlan;
import ru.itis.studycenter.internal.domain.StudyPlanRepository;
import ru.itis.studycenter.internal.infrastructure.notification.StudyPlanNotifier;

import java.util.List;

@Service
public class StudyCenterService implements StudyCenterApi {

    private static final String ADMIN_EMAIL = "admin@studycenter.ru";

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final StudyPlanRepository studyPlanRepository;

    /**
     * Основной канал может отсутствовать: без него приложение продолжает работать.
     * При наличии нескольких реализаций Spring выберет бин с @Primary.
     */
    private StudyPlanNotifier notifier;

    /**
     * Дополнительный канал тоже необязателен и выбирается по id бина через @Qualifier.
     */
    private StudyPlanNotifier adminNotifier;

    @Autowired
    public StudyCenterService(CourseRepository courseRepository,
                              StudentRepository studentRepository,
                              StudyPlanRepository studyPlanRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.studyPlanRepository = studyPlanRepository;
    }

    @Autowired(required = false)
    public void setNotifier(StudyPlanNotifier notifier) {
        this.notifier = notifier;
    }

    @Autowired(required = false)
    @Qualifier("smsNotifier")
    public void setAdminNotifier(StudyPlanNotifier adminNotifier) {
        this.adminNotifier = adminNotifier;
    }

    @Override
    public CourseInfo createCourse(CreateCourseInfo course) {
        if (course.getTitle() == null || course.getTitle().isBlank()) {
            throw new IllegalArgumentException("Название курса не может быть пустым");
        }

        if (course.getPrice() == null || course.getPrice() < 0) {
            throw new IllegalArgumentException("Цена курса должна быть неотрицательной");
        }

        Course newCourse = new Course(course.getTitle(), course.getDescription(), course.getPrice());

        courseRepository.save(newCourse);

        return toCourseInfo(newCourse);
    }

    @Override
    public List<CourseInfo> getCourses() {
        return courseRepository.findAll().stream().map(this::toCourseInfo).toList();
    }

    @Override
    public CourseInfo getCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Курс с id = " + id + " не найден"));

        return toCourseInfo(course);
    }

    @Override
    public StudentInfo getStudent(String email) {
        Student student = findStudent(email);

        return new StudentInfo(student.getId(), student.getFirstName(),
                student.getLastName(), student.getEmail());
    }

    @Override
    public List<CourseInfo> getStudyPlan(String email) {
        Student student = findStudent(email);

        StudyPlan plan = studyPlanRepository.findByStudentEmail(email)
                .orElseGet(() -> new StudyPlan(student));

        return plan.getCourses().stream().map(this::toCourseInfo).toList();
    }

    @Override
    public void addCourseToStudyPlan(String studentEmail, Long courseId) {
        Student student = findStudent(studentEmail);

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Курс с id = " + courseId + " не найден"));

        StudyPlan plan = studyPlanRepository.findByStudentEmail(studentEmail)
                .orElseGet(() -> new StudyPlan(student));

        if (plan.containsCourse(course)) {
            throw new IllegalStateException("Курс \"" + course.getTitle() + "\" уже есть в плане обучения");
        }

        plan.addCourse(course);
        studyPlanRepository.save(plan);

        if (notifier != null) {
            notifier.send(student.getEmail(), "Курс \"" + course.getTitle() + "\" добавлен в план обучения");
        }

        if (adminNotifier != null) {
            adminNotifier.send(ADMIN_EMAIL, "Студент " + student.getEmail()
                    + " добавил курс \"" + course.getTitle() + "\"");
        }
    }

    private Student findStudent(String email) {
        return studentRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Студент с email " + email + " не найден"));
    }

    private CourseInfo toCourseInfo(Course course) {
        return new CourseInfo(course.getId(), course.getTitle(), course.getDescription(), course.getPrice());
    }
}
