package com.zhangchen.day6;


import com.zhangchen.day5.Nurse;

public class Main {
    public static void main(String[] args) {

        Nurse nurse1 = new Nurse(1001L, "小王", "急诊科");

        Nurse nurse2 = new Nurse(1002L, "小李", "内科", 10);

        Nurse nurse3 = new Nurse(1003L, "小张", "外科");

        System.out.println(Nurse.getTotalNurses());


    }
}