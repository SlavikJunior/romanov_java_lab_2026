package ru.itis.studycenter.students.internal.infrastructure.database.jdbc;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import ru.itis.studycenter.students.internal.domain.Student;
import ru.itis.studycenter.students.internal.domain.StudentRepository;

@Component
public class StudentRepositoryJdbcImpl implements StudentRepository {

    //language=SQL
    private static final String SQL_FIND_BY_EMAIL =
            "select id, first_name, last_name, email from student where email = ?";

    private static final RowMapper<Student> ROW_MAPPER = (row, rowNumber) -> new Student(
            row.getLong("id"),
            row.getString("first_name"),
            row.getString("last_name"),
            row.getString("email"));

    private final JdbcTemplate jdbcTemplate;

    public StudentRepositoryJdbcImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Student findByEmail(String email) {
        try {
            return jdbcTemplate.queryForObject(SQL_FIND_BY_EMAIL, ROW_MAPPER, email);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
}
