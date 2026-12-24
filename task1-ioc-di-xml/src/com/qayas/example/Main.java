package com.qayas.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext container = new ClassPathXmlApplicationContext("application-context.xml");

        UserService userService = (UserService) container.getBean("userServiceBean");

        userService.notifyUser();
    }
}