package com.qayas.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Service
@Scope("prototype")
public class UserService {
    private NotificationService notificationService;
    private String name;
    private int age;

    @Autowired
    public UserService(@Qualifier("emailNotificationBean") NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Value("${applicationUser.name}")
    public void setName(String name) {
        this.name = name;
    }

    @Value("${applicationUser.age}")
    public void setAge(int age) {
        this.age = age;
    }

    public void notifyUser() {
        notificationService.send(String.format("Welcome %s, your age is %d", name, age));
    }

    @PostConstruct
    public void userServiceInit() {
        System.out.println("User service initialized");
    }

    @PreDestroy
    public void userServiceDestroy() {
        System.out.println("User service destroyed");
    }
}
