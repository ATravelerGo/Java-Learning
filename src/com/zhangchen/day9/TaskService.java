package com.zhangchen.day9;

public class TaskService {
    private final NotificationService notificationService;

    public TaskService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void createTask(String title) {
        if (!NotificationService.isValidMessage(title)) {
            throw new IllegalArgumentException("Invalid task title");
        }
        notificationService.send("Task created: " + title);
    }
}

