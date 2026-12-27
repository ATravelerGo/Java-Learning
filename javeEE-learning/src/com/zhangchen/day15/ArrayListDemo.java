package com.zhangchen.day15;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

    public static void main(String[] args) {
//
//        List<String> lists = new ArrayList<>(List.of("患者转运", "药品配送", "标本送检", "病房巡查"));
//
//        lists.add("设备检查");
//
//        lists.set(1, "药品领取");
//
//        lists.remove(2);
//
//        System.out.println(lists.contains("患者转运"));
//
//        System.out.println(lists.size());
//
//        for (String s : lists) {
//            System.out.println("s:" + s);
//        }

        ArrayList<Integer> numbers = new ArrayList<>();


        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        numbers.remove(Integer.valueOf(10));

        System.out.println(numbers);

    }
}
