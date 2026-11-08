package ru.itis.studycenter.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Создает схему базы из resources/sql/schema.sql при старте приложения.
 */
public class DatabaseCreator {

    private static final String SCHEMA_FILE = "sql/schema.sql";

    private DatabaseCreator() {
    }

    public static void createSchema(String url, String username, String password) {
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement()) {

            for (String sql : readSchema().split(";")) {
                String preparedSql = sql.trim();

                if (!preparedSql.isEmpty()) {
                    statement.execute(preparedSql);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static String readSchema() {
        try (InputStream inputStream = DatabaseCreator.class.getClassLoader().getResourceAsStream(SCHEMA_FILE)) {
            if (inputStream == null) {
                throw new IllegalStateException("Файл " + SCHEMA_FILE + " не найден в classpath");
            }

            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
