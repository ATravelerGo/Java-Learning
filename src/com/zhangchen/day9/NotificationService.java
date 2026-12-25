package com.zhangchen.day9;

public interface NotificationService {
    void send(String message);

    default void sendBatch(String[] messages) {
        for (String message : messages) {
            send(message);
        }
    }

    // 接口的静态方法不会被实现类继承
    static boolean isValidMessage(String message) {
        return message != null && !message.isBlank();
    }
}