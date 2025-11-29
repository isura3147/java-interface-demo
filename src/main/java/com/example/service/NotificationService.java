package com.example.service;

import java.io.IOException;

public interface NotificationService {
     void sendNotification(String recipient, String message) throws IOException;
}
