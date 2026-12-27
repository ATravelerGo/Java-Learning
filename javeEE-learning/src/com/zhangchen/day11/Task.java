package com.zhangchen.day11;

public class Task {
    private int status;

    public static void claimTask(long taskId, int status) {
        if (taskId <= 0) {
            throw new BusinessException(1001, "任务ID无效");
        }


        if (status != 0) {
            throw new BusinessException(1002, "任务已存在");
        }
        System.out.println("任务领取成功");
    }

}
