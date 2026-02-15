package com.example.spring_di_lab.service;

public interface NotificationService {
    String send(String to, String message);
    String getType();
}