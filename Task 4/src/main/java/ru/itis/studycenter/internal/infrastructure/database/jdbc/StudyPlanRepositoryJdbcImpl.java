package ru.itis.studycenter.internal.infrastructure.database.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.itis.studycenter.internal.domain.Course;
import ru.itis.studycenter.internal.domain.Student;
import ru.itis.studycenter.internal.domain.StudentRepository;
import ru.itis.studycenter.internal.domain.StudyPlan;
import ru.itis.studycenter.internal.domain.StudyPlanRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class StudyPlanRepositoryJdbcImpl implements StudyPlanRepository {

    //language=SQL
    private static final String SQL_FIND_BY_STUDENT = "select course_id, course_title, course_description, " +
            "course_price, added_at from study_plan where student_email = ? order by added_at, course_id";

    //language=SQL
    private static final String SQL_DELETE_BY_STUDENT = "delete from study_plan where student_email = ?";

    //language=SQL
    private static final String SQL_INSERT = "insert into study_plan " +
            "(student_email, course_id, course_title, course_description, course_price, added_at) " +
            "values (?, ?, ?, ?, ?, ?)";

    private final JdbcTemplate jdbcTemplate;
    private final StudentRepository studentRepository;

    public StudyPlanRepositoryJdbcImpl(JdbcTemplate jdbcTemplate, StudentRepository studentRepository) {
        this.jdbcTemplate = jdbcTemplate;
        this.studentRepository = studentRepository;
    }

    @Override
    public Optional<StudyPlan> findByStudentEmail(String email) {
        List<PlanRow> rows = jdbcTemplate.query(SQL_FIND_BY_STUDENT,
                (resultSet, rowNumber) -> new PlanRow(
                        new Course(
                                resultSet.getLong("course_id"),
                                resultSet.getString("course_title"),
                                resultSet.getString("course_description"),
                                resultSet.getDouble("course_price")),
                        resultSet.getObject("added_at", LocalDate.class)), email);

        if (rows.isEmpty()) {
            return Optional.empty();
        }

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("В плане указан неизвестный студент: " + email));

        List<Course> courses = rows.stream().map(PlanRow::course).toList();

        return Optional.of(new StudyPlan(student, rows.get(0).addedAt(), courses));
    }

    @Override
    public void save(StudyPlan studyPlan) {
        String email = studyPlan.getStudent().getEmail();

        jdbcTemplate.update(SQL_DELETE_BY_STUDENT, email);

        List<Course> courses = studyPlan.getCourses();

        jdbcTemplate.batchUpdate(SQL_INSERT, courses, courses.size(), (statement, course) -> {
            statement.setString(1, email);
            statement.setLong(2, course.getId());
            statement.setString(3, course.getTitle());
            statement.setString(4, course.getDescription());
            statement.setDouble(5, course.getPrice());
            statement.setObject(6, studyPlan.getCreatedAt());
        });
    }

    private record PlanRow(Course course, LocalDate addedAt) {
    }
}
