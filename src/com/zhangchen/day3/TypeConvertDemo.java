package com.zhangchen.day3;

import java.util.Arrays;
import java.util.Objects;
import java.util.StringJoiner;

public class TypeConvertDemo {
    public static void main(String[] args) {

//        int a = 5;
//        int b = 2;
//        double result = (double) a / b;
//        System.out.println(result);

//        long a = 2147483648L;
//        int b = Math.toIntExact(a);
//
//        System.out.println(b);
//
//        Integer d = null;


//        byte a = 127;
//        a++;
//
//        System.out.println(a);
//
//        Integer a = 10;
//        Integer b = 20;
//
//        int c = a + b;
//
//        System.out.println(c);

//        Integer a = 100;
//        Integer b = 100;
//
//        Integer c = 200;
//        Integer d = 200;
//
//        System.out.println(a == b);
//        System.out.println(c == d);

//        Integer a = 200;
//        int b = 200;
//
//        System.out.println(a == b);

//        Integer a = null;
//        Integer b = null;
//
//        System.out.println(Objects.equals(a, b));

//        Integer a = 100;
//        Long b = 100L;
//
//        System.out.println(a.equals(b));

//        StringBuilder arr = new StringBuilder();

//        for (int i = 0; i < 10; i++) {
//
//            if (i == 9) {
//                arr.append(i);
//            } else {
//                arr.append(i);
//                arr.append(',');
//
//            }
//
//        }
//
//        StringJoiner sj = new StringJoiner(",");
//
//        for (int i = 0; i < 10; i++) {
//
//            sj.add(String.valueOf(i));
//
//        }
//
//        System.out.println(sj);


//        String username = "  ZhangChen  ";
//        String email = "zhangchen@example.com";
//        String password = "12345678";

        //请编写代码实现以下功能。
        //1. 去除用户名首尾空白。
        //2. 判断用户名是否为空。
        //3. 简单判断邮箱是否包含 @。
        //4. 判断密码长度是否至少为 8 位。
        //5. 将用户名转换为小写并输出。

//        username = username.strip();
//
//        if (username == null || username.isBlank()) {
//            System.out.println("用户名不能为空");
//        }
//
//        if (email.contains("@")) {
//            System.out.println("邮箱包含@");
//        }
//
//        if (password.length() < 8) {
//            System.out.println("密码长度至少为8位");
//        }
//
//        System.out.println(username.toLowerCase());

//
//        int[] arr = new int[3];
//
//        System.out.println(arr[0]);

//
//        int[] taskCounts = {12, 8, 15, 6, 20};
//
////        请使用数组及循环实现以下功能。
////        1. 计算所有护士完成的任务总数。
////        2. 计算平均完成任务数量，保留小数。
////        3. 找出完成任务数量最多的护士对应的任务数。
////        4. 统计完成任务数量大于等于 10 的护士人数。
//
//        int total = 0;
//
//        int maxTask = taskCounts[0];
//
//        int count = 0;
//
//        for (int i = 0; i < taskCounts.length; i++) {
//            total += taskCounts[i];
//
//            if (taskCounts[i] > maxTask) {
//                maxTask = taskCounts[i];
//            }
//
//            if (taskCounts[i] >= 10) {
//                count++;
//            }
//
//        }
//
//        double avg = (double) total / taskCounts.length;
//
//        System.out.println(total);
//        System.out.println(avg);
//        System.out.println(maxTask);
//        System.out.println(count);


//        int[] a = {1, 2, 3};
//        int[] b = {1, 2, 3};
//
//        System.out.println(a == b);
//        System.out.println(a.equals(b));
//        System.out.println(Arrays.equals(a, b));


        int[] a = {3, 1, 2};
        int[] b = a;

        Arrays.sort(b);

        System.out.println(Arrays.toString(a));
    }
}
