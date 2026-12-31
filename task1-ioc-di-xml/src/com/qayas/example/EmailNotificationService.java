package com.qayas.example;

import org.springframework.stereotype.Component;

@Component("emailNotificationBean")
public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Email Notification: " + message);
    }
}
