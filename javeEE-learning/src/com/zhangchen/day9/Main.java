package com.zhangchen.day9;

public class Main {
    public static void main(String[] args) {
//        Employee[] employees = {
//                new Nurse(1001L, "小王", "急诊科"),
//                new Doctor(2001L, "李医生", "内科")
//        };
//
//        for (Employee employee : employees) {
//            employee.work();
//            employee.printInfo();
//        }

//        NotificationService sms = new SmsNotification();
//        sms.sendBatch(new String[]{"message1", "message2"});
//        System.out.println(NotificationService.isValidMessage("你好呀"));

        TaskService taskService1 = new TaskService(
                new WebSocketNotification()
        );

        taskService1.createTask("患者转运");

        TaskService taskService2 = new TaskService(
                new SmsNotification()
        );

        taskService2.createTask("药品配送");
    }
}
