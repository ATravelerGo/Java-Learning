package com.zhangchen.day12;


public class Main {
    public static void main(String[] args) {
//        try {
//            throw new BusinessException(ErrorCode.TASK_NOT_FOUND);
//        } catch (BusinessException e) {
//            System.out.println(e.getCode());
//            System.out.println(e.getMessage());
//        }

//        Task task = new Task(1L);
//
//        Task.OperationLog log = task.new OperationLog();
//
//        log.printLog();

//        TaskCallback callback = new TaskCallback() {
//            @Override
//            public void onComplete(long taskId) {
//                System.out.println("任务" + taskId + "完成");
//            }
//        };
//
//        callback.onComplete(1001L);

        TaskCallback callback = (long id) -> {
            System.out.println("任务" + id + "完成");
        };

        callback.onComplete(1002L);
    }
}
