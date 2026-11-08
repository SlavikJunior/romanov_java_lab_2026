package ru.itis.studycenter.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.itis.studycenter.config.ApplicationConfig;

public class Main {

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(ApplicationConfig.class)) {

            context.getBean(DemoRunner.class).run();
        }
    }
}
