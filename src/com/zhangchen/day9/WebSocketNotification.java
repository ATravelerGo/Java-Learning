package com.zhangchen.day9;

public class WebSocketNotification implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("Sending notification via WebSocket: " + message);
    }
}
