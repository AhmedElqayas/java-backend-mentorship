package com.qayas.example;

public class UserService {
    private NotificationService notificationService;
    private String name;
    private int age;

    public UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void notifyUser() {
        notificationService.send(String.format("Welcome %s, your age is %d", name, age));
    }
}
