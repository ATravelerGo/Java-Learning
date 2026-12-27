package com.zhangchen.day12;

public enum ErrorCode {

    INVALID_TASK_ID(1001, "任务ID无效"),
    TASK_ALREADY_CLAIMED(1002, "任务已被领取"),
    TASK_NOT_FOUND(1003, "任务不存在"),
    USER_NOT_FOUND(2001, "用户不存在");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
