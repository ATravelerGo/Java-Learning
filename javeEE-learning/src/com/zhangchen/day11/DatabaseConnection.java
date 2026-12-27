package com.zhangchen.day11;

public class DatabaseConnection implements AutoCloseable {

    public DatabaseConnection() {
        System.out.println("数据库建立连接");
    }

    public void query() {
        System.out.println("数据库查询");
    }

    @Override
    public void close() {
        System.out.println("关闭数据库连接");

    }
}
