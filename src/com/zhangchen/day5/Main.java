package com.zhangchen.day5;

public class Main {
    public static void main(String[] args) {

        Nurse nurse = new Nurse(1001L, "11", "急诊科", 1);


        nurse.completeTask();
        nurse.completeTask(5);

        nurse.printInfo();

    }
}
