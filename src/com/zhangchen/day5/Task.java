package com.zhangchen.day5;

public class Task {
    long id;
    String title;
    int status;


    public Task(long id, String title, int status) {
        this.id = id;
        this.title = title;
        this.status = status;
    }

    public void printInfo() {
        System.out.println("任务编号:" + id);
        System.out.println("任务名称:" + title);
        System.out.println("任务状态:" + status);
    }
}
