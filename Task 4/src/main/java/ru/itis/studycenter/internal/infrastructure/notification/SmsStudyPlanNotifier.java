package ru.itis.studycenter.internal.infrastructure.notification;

import org.springframework.stereotype.Component;

/**
 * Дополнительный канал: выбирается явно через @Qualifier("smsNotifier").
 */
@Component("smsNotifier")
public class SmsStudyPlanNotifier implements StudyPlanNotifier {

    @Override
    public void send(String email, String message) {
        System.out.println("[SMS -> " + email + "] " + message);
    }
}
