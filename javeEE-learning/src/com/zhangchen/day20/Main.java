package com.zhangchen.day20;

import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {


//        List<Integer> nums = List.of(1, 2, 3, 4, 5);
//
////        List<Integer> nums2 = nums.stream().filter(n -> n > 3).toList();
////        System.out.println(nums2);
//
//        List<Integer> nums1 = nums.stream().sorted(Comparator.reverseOrder()).toList();
//
//        System.out.println(nums1);

        List<User> users = List.of(
                new User(1L, "张三", 25),
                new User(2L, "李四", 20),
                new User(3L, "王五", 30)
        );

        List<User> sortedUsers = users.stream().sorted(Comparator.comparing(User::getAge).reversed()).toList();

        System.out.println(sortedUsers);


    }
}
