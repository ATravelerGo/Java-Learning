package com.zhangchen.day6;

public class Nurse {
    private final long id;
    private String name;
    private String department;
    private int completedTasks;
    private static int totalNurses;

    private static final int DEFAULT_COMPLETED_TASKS = 0;

    static {
        totalNurses = 0;
        System.out.println("Nurse 类初始化");
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public static int getTotalNurses() {
        return totalNurses;
    }

    public int getCompletedTasks() {
        return completedTasks;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("姓名不能为空");
        }
    }

    public void setName(String name) {

        validateName(name);

        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Nurse(long id, String name, String department, int completedTasks) {
        this.id = id;
        setName(name);
        setDepartment(department);
        if (completedTasks < 0) {
            throw new IllegalArgumentException("初始任务数量不能为负数");
        }
        this.completedTasks = completedTasks;
        totalNurses++;
        System.out.println("创建 Nurse 对象");
    }

    public Nurse(long id, String name, String department) {
        this(id, name, department, 0);
    }

    public void printInfo() {
        System.out.println(id + name + department + completedTasks);
    }

    public void completeTask() {
        completeTask(1);
    }

    public void completeTask(int count) {

        if (count <= 0) {
            System.out.println("禁止传入小于等于0的任务数量");
            throw new IllegalArgumentException("任务数量必须大于0");
        }


        completedTasks += count;
    }

}
