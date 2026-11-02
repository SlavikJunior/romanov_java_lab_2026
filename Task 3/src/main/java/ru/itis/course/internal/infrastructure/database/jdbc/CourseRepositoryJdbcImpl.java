package ru.itis.course.internal.infrastructure.database.jdbc;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import ru.itis.course.internal.domain.Course;
import ru.itis.course.internal.domain.CourseRepository;

import java.util.List;

@Component
public class CourseRepositoryJdbcImpl implements CourseRepository {

    //language=SQL
    private static final String SQL_FIND_ALL = "select id, title, description, price from course order by id";

    //language=SQL
    private static final String SQL_FIND_BY_ID = "select id, title, description, price from course where id = ?";

    private static final RowMapper<Course> ROW_MAPPER = (row, rowNumber) -> new Course(
            row.getLong("id"),
            row.getString("title"),
            row.getString("description"),
            row.getDouble("price"));

    private final JdbcTemplate jdbcTemplate;

    public CourseRepositoryJdbcImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Course> findAll() {
        return jdbcTemplate.query(SQL_FIND_ALL, ROW_MAPPER);
    }

    @Override
    public Course findById(Long id) {
        try {
            return jdbcTemplate.queryForObject(SQL_FIND_BY_ID, ROW_MAPPER, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
}
