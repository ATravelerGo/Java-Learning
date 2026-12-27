package com.zhangchen.day21;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {


//        Class<?> clazzz = Class.forName("com.zhangchen.day21.User");
//
//        System.out.println(clazzz.getName());

        Class<?> clatt = User.class;

//        System.out.println(clatt.getName());
//        System.out.println(clatt.getSimpleName());
//        System.out.println(clatt.getPackageName());
//        System.out.println(clatt.getSuperclass());

//        Field[] fields = clatt.getDeclaredFields();
//
//
//        for (Field field : fields) {
//            System.out.println(field.getName());
//        }


//        User user = new User();
//        try {
//            Field field = clatt.getDeclaredField("name");
//            // 允许反射访问私有字段
//            field.setAccessible(true);
//
//
//            System.out.println(field.getName());
//
//            field.set(user, "张辰");
//
//            System.out.println(field.get(user));
//
//        } catch (NoSuchFieldException | IllegalAccessException e) {
//            e.printStackTrace();
//        }
        Class<User> classUser = User.class;
        Constructor<?>[] constructors = classUser.getDeclaredConstructors();

        for (Constructor<?> constructor : constructors) {
            System.out.println(constructor);
        }

    }
}


class TaskService {
    @Permission(value = "user:list", required = false)
    @Log(value = "创建任务", enabled = false)
    public void createTask() {
        System.out.println("创建任务");
    }

    @Permission("user:delete")
    @Log(value = "删除任务", enabled = false)
    public void deleteTask() {
        System.out.println("删除任务");
    }
}