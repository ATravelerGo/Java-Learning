package com.zhangchen.day4;

public class Function {


    public static void main(String[] args) {

        int[] taskCounts = {12, 8, 15, 6, 20};

        System.out.println(getTotal(taskCounts));
        System.out.println(getAverage(taskCounts));
        System.out.println(getMax(taskCounts));
        System.out.println(getQualifiedCount(taskCounts, 10));

    }

    public static int getTotal(int[] tasks) {
        int total = 0;
        for (int number : tasks) {
            total += number;
        }
        return total;
    }

    public static double getAverage(int[] tasks) {
        int total = getTotal(tasks);

        return (double) total / tasks.length;
    }

    public static int getMax(int[] tasks) {
        int max = tasks[0];

        for (int i = 1; i < tasks.length; i++) {
            if (tasks[i] > max) {
                max = tasks[i];
            }
        }
        return max;
    }

    public static int getQualifiedCount(int[] tasks, int requireNumber) {

        int total = 0;

        for (int task : tasks) {
            if (task >= requireNumber) {
                total += 1;
            }
        }
        return total;


    }


}



