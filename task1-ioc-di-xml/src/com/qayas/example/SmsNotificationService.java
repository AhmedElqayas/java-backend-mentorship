package com.qayas.example;

public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("SMS Notification: " + message);
    }
}
