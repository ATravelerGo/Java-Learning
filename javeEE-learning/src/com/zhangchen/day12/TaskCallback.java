package com.zhangchen.day12;

@FunctionalInterface
public interface TaskCallback {
    void onComplete(long id);
}
