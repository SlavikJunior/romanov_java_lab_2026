package ru.itis.studycenter.internal.infrastructure.database.jdbc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import ru.itis.studycenter.internal.domain.Course;
import ru.itis.studycenter.internal.domain.CourseRepository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepositoryJdbcImpl implements CourseRepository {

    //language=SQL
    private static final String SQL_FIND_ALL = "select id, title, description, price from course order by id";

    //language=SQL
    private static final String SQL_FIND_BY_ID = "select id, title, description, price from course where id = ?";

    //language=SQL
    private static final String SQL_INSERT = "insert into course (title, description, price) values (?, ?, ?)";

    private static final RowMapper<Course> ROW_MAPPER = (row, rowNumber) -> new Course(
            row.getLong("id"),
            row.getString("title"),
            row.getString("description"),
            row.getDouble("price"));

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public CourseRepositoryJdbcImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Course> findAll() {
        return jdbcTemplate.query(SQL_FIND_ALL, ROW_MAPPER);
    }

    @Override
    public Optional<Course> findById(Long id) {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(SQL_FIND_BY_ID, ROW_MAPPER, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public void save(Course course) {
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement statement = connection.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, course.getTitle());
            statement.setString(2, course.getDescription());
            statement.setDouble(3, course.getPrice());

            return statement;
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            course.setId(keyHolder.getKey().longValue());
        }
    }
}
