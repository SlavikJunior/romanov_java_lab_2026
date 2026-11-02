package ru.itis.studycenter.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * Создает локальную базу H2, схему из resources/sql/schema.sql и демо-данные.
 */
public class DatabaseInitializer {

    private static final String PROPERTIES_FILE = "application.properties";
    private static final String SCHEMA_FILE = "sql/schema.sql";

    private DatabaseInitializer() {
    }

    public static void prepare() {
        Properties properties = loadProperties();
        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");
        String driver = properties.getProperty("db.driver-class-name");

        try {
            Class.forName(driver);

            try (Connection connection = DriverManager.getConnection(url, username, password)) {
                executeSchema(connection);
                insertDemoData(connection);
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();

        try (InputStream inputStream = DatabaseInitializer.class.getClassLoader()
                .getResourceAsStream(PROPERTIES_FILE)) {
            if (inputStream == null) {
                throw new IllegalStateException("Файл " + PROPERTIES_FILE + " не найден в classpath");
            }

            properties.load(inputStream);
            return properties;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void executeSchema(Connection connection) throws SQLException {
        String script = readResource(SCHEMA_FILE);

        try (Statement statement = connection.createStatement()) {
            for (String sql : script.split(";")) {
                String preparedSql = sql.trim();

                if (!preparedSql.isEmpty()) {
                    statement.execute(preparedSql);
                }
            }
        }
    }

    private static void insertDemoData(Connection connection) throws SQLException {
        if (count(connection, "student") == 0) {
            insertStudent(connection, "Vyacheslav", "Romanov", "student@gmail.com");
            insertStudent(connection, "Lev", "Talitskiy", "lev@gmail.com");
            insertStudent(connection, "Mila", "Galitskaya", "mila@gmail.com");
        }
    }

    private static long count(Connection connection, String table) throws SQLException {
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("select count(*) from " + table)) {
            resultSet.next();
            return resultSet.getLong(1);
        }
    }

    private static void insertStudent(Connection connection, String firstName, String lastName, String email)
            throws SQLException {
        //language=SQL
        String sql = "insert into student (first_name, last_name, email) values (?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, firstName);
            statement.setString(2, lastName);
            statement.setString(3, email);
            statement.executeUpdate();
        }
    }

    private static String readResource(String fileName) {
        try (InputStream inputStream = DatabaseInitializer.class.getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                throw new IllegalStateException("Файл " + fileName + " не найден в classpath");
            }

            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
