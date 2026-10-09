package ru.itis.studycenter.infrastructure.repository.db;

import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.model.StudyPlan;
import ru.itis.studycenter.domain.repository.StudentRepository;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Хранение плана обучения в H2. Строка таблицы — один курс в плане студента,
 * поэтому план сохраняется как «удалить старое состояние и записать новое».
 */
public class StudyPlanRepositoryH2 implements StudyPlanRepository {

    //language=SQL
    private static final String SQL_DELETE_BY_STUDENT = "delete from study_plan where student_email = ?";

    //language=SQL
    private static final String SQL_INSERT = "insert into study_plan " +
            "(student_email, course_id, course_title, course_description, course_price, added_at) values (?, ?, ?, ?, ?, ?)";

    //language=SQL
    private static final String SQL_FIND_BY_STUDENT = "select course_id, course_title, course_description, course_price, added_at " +
            "from study_plan where student_email = ? order by added_at, course_id";

    private final Connection connection;
    private final StudentRepository studentRepository;

    public StudyPlanRepositoryH2(Connection connection, StudentRepository studentRepository) {
        this.connection = connection;
        this.studentRepository = studentRepository;
    }

    @Override
    public StudyPlan findByStudentEmail(String email) {
        try (PreparedStatement statement = connection.prepareStatement(SQL_FIND_BY_STUDENT)) {
            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Course> courses = new ArrayList<>();
                LocalDate createdAt = null;

                while (resultSet.next()) {
                    if (createdAt == null) {
                        createdAt = resultSet.getObject("added_at", LocalDate.class);
                    }

                    courses.add(new Course(
                            resultSet.getLong("course_id"),
                            resultSet.getString("course_title"),
                            resultSet.getString("course_description"),
                            resultSet.getDouble("course_price")));
                }

                if (createdAt == null) {
                    return null;
                }

                Student student = studentRepository.findByEmail(email);

                if (student == null) {
                    throw new IllegalStateException("В плане указан неизвестный студент: " + email);
                }

                return new StudyPlan(student, createdAt, courses);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void save(StudyPlan studyPlan) {
        try {
            connection.setAutoCommit(false);

            try (PreparedStatement delete = connection.prepareStatement(SQL_DELETE_BY_STUDENT)) {
                delete.setString(1, studyPlan.getStudent().getEmail());
                delete.executeUpdate();
            }

            try (PreparedStatement insert = connection.prepareStatement(SQL_INSERT)) {
                for (Course course : studyPlan.getCourses()) {
                    insert.setString(1, studyPlan.getStudent().getEmail());
                    insert.setLong(2, course.getId());
                    insert.setString(3, course.getTitle());
                    insert.setString(4, course.getDescription());
                    insert.setDouble(5, course.getPrice());
                    insert.setObject(6, studyPlan.getCreatedAt());
                    insert.addBatch();
                }

                insert.executeBatch();
            }

            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException rollbackException) {
                e.addSuppressed(rollbackException);
            }

            throw new RuntimeException(e);
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
