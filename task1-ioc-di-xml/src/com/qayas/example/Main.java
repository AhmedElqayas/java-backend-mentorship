package com.qayas.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext container = new ClassPathXmlApplicationContext("application-context.xml");

        //Check notification service
        UserService userService = (UserService) container.getBean("userService");
        userService.notifyUser();


        //Check bean scopes
        UserService service1 = (UserService) container.getBean("userService");
        UserService service2 = (UserService) container.getBean("userService");

        System.out.println("Service1 = Service2: " + (service1 == service2));

        ((ClassPathXmlApplicationContext) container).close();

        //Check singleton design pattern
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        System.out.println("Logger1 = Logger2: " + (logger1 == logger2));

    }
}