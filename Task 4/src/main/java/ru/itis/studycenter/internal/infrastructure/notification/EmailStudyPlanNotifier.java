package ru.itis.studycenter.internal.infrastructure.notification;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/**
 * Основной канал оповещения: используется при внедрении зависимости по типу
 * (см. @Primary в сервисе).
 */
@Primary
@Component("emailNotifier")
public class EmailStudyPlanNotifier implements StudyPlanNotifier {

    @Override
    public void send(String email, String message) {
        System.out.println("[EMAIL -> " + email + "] " + message);
    }
}
