package com.example.service.impl;

import com.example.service.NotificationService;

import java.io.IOException;

public class EmailNotificationService implements NotificationService {

    @Override
    public void sendNotification(String recipient, String message) throws IOException {
        System.out.println("hey " + recipient + " you have an email : " + message);
    }
}
