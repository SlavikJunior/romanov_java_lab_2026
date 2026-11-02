package ru.itis.studycenter.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import ru.itis.studycenter.util.DatabaseInitializer;

import javax.sql.DataSource;

@Configuration
@ComponentScan(basePackages = {"ru.itis.studycenter", "ru.itis.course"})
@PropertySource("classpath:application.properties")
public class ApplicationConfig {

    @Autowired
    private Environment environment;

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }

    @Bean
    public DataSource dataSource() {
        DatabaseInitializer.prepare();

        return new DriverManagerDataSource(
                environment.getProperty("db.url"),
                environment.getProperty("db.username"),
                environment.getProperty("db.password"));
    }
}
