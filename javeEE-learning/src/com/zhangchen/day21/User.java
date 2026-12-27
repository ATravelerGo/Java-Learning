package com.zhangchen.day21;

public class User {
    private long id;

    private String name;

    public int age;

    public User(long id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public void printInfo() {
        System.out.println("用户信息");
    }
}
