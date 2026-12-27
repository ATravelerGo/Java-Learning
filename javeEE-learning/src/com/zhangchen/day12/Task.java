package com.zhangchen.day12;

public class Task {
    private final long id;

    public Task(long id) {
        this.id = id;
    }

    public class OperationLog {
        public void printLog() {
            System.out.println("Task " + id + " operation log");
        }
    }
}
