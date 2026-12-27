package com.zhangchen.day9;

public class Doctor extends Employee {
    private int diagnosedPatients;

    public Doctor(long id, String name, String department) {
        super(id, name, department);
        this.diagnosedPatients = 0;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("已诊断患者数量：" + diagnosedPatients);
    }

    @Override
    public void work() {
        System.out.println("医生正在执行护理任务");

    }

    public void diagnose() {
        this.diagnosedPatients += 1;
    }

    public int getDiagnosedPatients() {
        return diagnosedPatients;
    }
}
