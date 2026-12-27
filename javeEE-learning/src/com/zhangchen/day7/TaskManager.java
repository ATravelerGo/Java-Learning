package com.zhangchen.day7;

public class TaskManager {
    private final Task[] tasks;
    private int size;

    public TaskManager(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("任务容量必须大于0");
        }
        this.tasks = new Task[capacity];
        this.size = 0;
    }

    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("新增的任务不能为空");
        }

        if (findTaskById(task.getId()) != null) {
            throw new IllegalArgumentException("不能重复添加任务");
        }

        if (size >= tasks.length) {
            throw new IllegalStateException("任务列表已满");
        }

        this.tasks[size] = task;
        size += 1;
    }

    public Task findTaskById(long id) {
        for (int i = 0; i < size; i++) {
            Task task = tasks[i];
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public int getTaskCount() {
        return size;
    }

    public int countByStatus(int status) {
        int count = 0;
        for (int i = 0; i < size; i++) {
            Task task = tasks[i];
            if (task.getStatus() == status) {
                count += 1;
            }
        }
        return count;
    }

    public void printAllTasks() {
        for (int i = 0; i < size; i++) {
            tasks[i].printInfo();
            System.out.println("--------------------");
        }
    }

}
