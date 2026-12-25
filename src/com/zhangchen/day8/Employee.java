package com.zhangchen.day8;

public abstract class Employee {

    private final long id;
    private String name;
    private String department;

    public Employee(long id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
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

    public void printInfo() {
        System.out.println("编号：" + id);
        System.out.println("姓名：" + name);
        System.out.println("部门：" + department);
    }

    public abstract void work();
}
