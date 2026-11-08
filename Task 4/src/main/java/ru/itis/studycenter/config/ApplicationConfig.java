package ru.itis.studycenter.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import ru.itis.studycenter.util.DatabaseCreator;

import javax.sql.DataSource;

@Configuration
@ComponentScan(basePackages = "ru.itis.studycenter")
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
        String url = environment.getProperty("db.url");
        String username = environment.getProperty("db.username");
        String password = environment.getProperty("db.password");

        DatabaseCreator.createSchema(url, username, password);

        return new DriverManagerDataSource(url, username, password);
    }
}
