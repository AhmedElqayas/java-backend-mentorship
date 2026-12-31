package com.qayas.example;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component("smsNotificationBean")
public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("SMS Notification: " + message);
    }
}
