package service.impl;

import lombok.extern.slf4j.Slf4j;
import service.NotificationService;

@Slf4j
public class SmsNotification implements NotificationService {
    @Override public void sendNotification(String message, String email, String phone) {
        log.info("[SMS] На номер <{}> отправлено уведомление: {}", phone, message);
    }
}
