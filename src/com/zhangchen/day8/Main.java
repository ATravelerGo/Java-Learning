package com.zhangchen.day8;

public class Main {
    public static void main(String[] args) {
        Nurse nurse = new Nurse(1001L, "小王", "急诊科");

        nurse.printInfo();
        nurse.completeTask();

        Doctor doctor = new Doctor(2001L, "李医生", "内科");

        doctor.printInfo();
        doctor.diagnose();
    }
}
