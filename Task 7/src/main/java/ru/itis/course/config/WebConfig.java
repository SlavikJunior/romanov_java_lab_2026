package ru.itis.course.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

/**
 * Конфигурация для сервлет-контейнера: включает Spring MVC поверх ядра приложения.
 */
@Configuration
@EnableWebMvc
@Import(ApplicationConfig.class)
public class WebConfig {

}
