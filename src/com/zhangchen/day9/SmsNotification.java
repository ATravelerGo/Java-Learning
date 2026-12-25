package com.zhangchen.day9;

public class SmsNotification implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sending notification via SMS: " + message);
    }
}
