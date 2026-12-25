package com.zhangchen.day7;

public class Task {
    private final long id;
    private String title;
    private int status;
    private Nurse executor;
    private static int totalTasks;

    public static final int PENDING = 0;
    public static final int PROCESSING = 1;
    public static final int COMPLETED = 2;
    public static final int CANCELLED = 3;


    private static void verifyTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("任务名称不能为空");
        }
    }

    public Task(long id, String title) {
        this.id = id;
        verifyTitle(title);
        this.title = title;
        this.status = PENDING;
        totalTasks += 1;
    }


    public void claim(Nurse nurse) {
        if (nurse == null) {
            throw new IllegalArgumentException("护士不能为空");
        }
        if (status != PENDING) {
            throw new IllegalStateException("当前任务不可领取");
        }
        this.executor = nurse;
        this.status = PROCESSING;
    }

    public void complete() {
        if (status != PROCESSING) {
            throw new IllegalStateException("当前任务不可完成");
        }

        this.executor.completeTask();
        this.status = COMPLETED;
    }

    public void cancel() {
        if (status != PROCESSING && status != PENDING) {
            throw new IllegalStateException("当前任务不可取消");
        }
        this.status = CANCELLED;
    }

    public void printInfo() {
        System.out.println("任务Id：" + id);
        System.out.println("任务title：" + title);
        System.out.println("任务状态：" + getStatusName());

        if (executor == null) {
            System.out.println("执行护士：未领取");
        } else {
            System.out.println("执行护士：" + executor.getName());
        }


    }

    public int getStatus() {
        return status;
    }

    public static int getTotalTasks() {
        return totalTasks;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getStatusName() {
        return switch (status) {
            case PENDING -> "待领取";
            case PROCESSING -> "执行中";
            case COMPLETED -> "已完成";
            case CANCELLED -> "已取消";
            default -> "未知状态";
        };
    }
}
