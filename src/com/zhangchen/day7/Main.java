package com.zhangchen.day7;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager(10);

        Task task1 = new Task(1L, "患者转运");
        Task task2 = new Task(2L, "药品配送");
        Task task3 = new Task(3L, "标本送检");

        manager.addTask(task1);
        manager.addTask(task2);
        manager.addTask(task3);

        Nurse nurse = new Nurse(1001L, "小王", "急诊科");

        task1.claim(nurse);
        task1.complete();

        System.out.println(manager.getTaskCount());
        System.out.println(manager.countByStatus(Task.PENDING));
        System.out.println(manager.countByStatus(Task.COMPLETED));

        manager.printAllTasks();
    }
}
