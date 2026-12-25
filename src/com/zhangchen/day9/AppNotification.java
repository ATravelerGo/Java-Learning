package com.zhangchen.day9;

public class AppNotification implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sending notification via App: " + message);
    }
}
