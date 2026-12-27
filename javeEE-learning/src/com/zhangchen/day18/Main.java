package com.zhangchen.day18;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();


        String[] executors = {
                "小王",
                "小李",
                "小王",
                "小张",
                "小李",
                "小王"
        };


        for (String name : executors) {
            map.put(name, map.getOrDefault(name, 0) + 1);
        }

        System.out.println("每个护士完成的任务数" + map);

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        int count = 0;
        int max = 0;

        for (int value : map.values()) {
            count += value;

            if (value > max)
                max = value;
        }

        System.out.println("总任务数:" + count);
        System.out.println("最大任务数:" + max);


    }
}
