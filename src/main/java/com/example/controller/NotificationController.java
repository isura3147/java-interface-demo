package com.example.controller;

import com.example.service.NotificationService;

import java.io.IOException;

public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void alertUser(String recipient, String message) {
        try {
            notificationService.sendNotification(recipient, message);
        } catch (IOException e) {
            System.err.println("Failed to send notification: " + e.getMessage());
        }
    }
}
