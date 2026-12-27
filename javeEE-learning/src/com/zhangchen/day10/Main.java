package com.zhangchen.day10;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

//        User user1 = new User(1001L, "张辰", 25);
//        User user2 = new User(1001L, "小张", 26);
//        User user3 = new User(1002L, "张辰", 25);
//
//        System.out.println(user1 == user2);
//        System.out.println(user1.equals(user2));
//        System.out.println(user1.equals(user3));
//        System.out.println(user1.equals(null));
//
//        System.out.println(user1);

        HashSet<User> hashSet = new HashSet<User>();

        hashSet.add(new User(1001L, "张辰", 25));
        hashSet.add(new User(1001L, "小张", 26));


        System.out.println("hashSet的size为：" + hashSet.size());
    }

    public static void test() throws IOException {
        throw new IOException("读取失败");
    }


}
