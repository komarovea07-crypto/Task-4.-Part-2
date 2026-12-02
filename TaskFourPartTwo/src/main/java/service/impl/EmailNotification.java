package service.impl;

import lombok.extern.slf4j.Slf4j;
import service.NotificationService;

@Slf4j
public class EmailNotification implements NotificationService {
    @Override public void sendNotification(String message, String email, String phone) {
        log.info("[EMAIL] На адрес <{}> отправлено уведомление: {}", email, message);
    }
}
