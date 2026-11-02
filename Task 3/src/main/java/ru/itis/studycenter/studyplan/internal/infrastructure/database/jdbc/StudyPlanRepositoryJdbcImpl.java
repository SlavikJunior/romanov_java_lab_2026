package ru.itis.studycenter.studyplan.internal.infrastructure.database.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import ru.itis.studycenter.studyplan.internal.domain.StudyPlanItem;
import ru.itis.studycenter.studyplan.internal.domain.StudyPlanRepository;

import java.time.LocalDate;
import java.util.List;

@Component
public class StudyPlanRepositoryJdbcImpl implements StudyPlanRepository {

    //language=SQL
    private static final String SQL_FIND_BY_STUDENT =
            "select course_id, added_at from study_plan where student_email = ? order by added_at, course_id";

    //language=SQL
    private static final String SQL_INSERT =
            "insert into study_plan (student_email, course_id, added_at) values (?, ?, ?)";

    private final JdbcTemplate jdbcTemplate;

    public StudyPlanRepositoryJdbcImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<StudyPlanItem> findByStudentEmail(String email) {
        return jdbcTemplate.query(SQL_FIND_BY_STUDENT,
                (row, rowNumber) -> new StudyPlanItem(
                        row.getLong("course_id"),
                        row.getObject("added_at", LocalDate.class)),
                email);
    }

    @Override
    public void save(String studentEmail, Long courseId) {
        jdbcTemplate.update(SQL_INSERT, studentEmail, courseId, LocalDate.now());
    }
}
