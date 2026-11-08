package ru.itis.studycenter.internal.infrastructure.notification;

/**
 * Канал оповещения о событиях учебного центра.
 */
public interface StudyPlanNotifier {

    void send(String email, String message);
}
