package com.zhangchen.day9;

public class Nurse extends Employee {

    private int completedTasks;

    public Nurse(long id, String name, String department) {
        super(id, name, department);
        this.completedTasks = 0;
    }

    @Override
    public void work() {
        System.out.println("护士正在执行护理任务");
    }

    public void completeTask() {
        completedTasks++;
    }

    public int getCompletedTasks() {
        return completedTasks;
    }
}
