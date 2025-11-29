package com.example;

import com.example.controller.NotificationController;
import com.example.service.impl.EmailNotificationService;
import com.example.service.impl.SmsNotificationService;

public class Main {
    public static void main(String[] args) {
        NotificationController notificationControllerA = new NotificationController(new EmailNotificationService());
        NotificationController notificationControllerB = new NotificationController(new SmsNotificationService());

        notificationControllerA.alertUser("John", "Hi! It's your mum. I'm using Email!");
        notificationControllerB.alertUser("John", "Hi! It's your mum. I'm using Sms!");
    }
}