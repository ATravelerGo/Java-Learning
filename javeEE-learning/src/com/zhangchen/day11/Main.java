package com.zhangchen.day11;

import static com.zhangchen.day11.Task.claimTask;

public class Main {
    public static void main(String[] args) {

//        try {
//            claimTask(0L, 0);
//            claimTask(1001L, 1);
//            claimTask(1001L, 0);
//        } catch (BusinessException e) {
//            System.out.println("错误码：" + e.getCode());
//            System.out.println("错误信息：" + e.getMessage());
//        }


        try (DatabaseConnection dc = new DatabaseConnection()
        ) {
            dc.query();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
