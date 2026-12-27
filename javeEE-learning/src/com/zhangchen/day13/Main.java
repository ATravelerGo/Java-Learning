package com.zhangchen.day13;

public class Main {
    public static void main(String[] args) {

        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;
        Calculator divide = (a, b) -> a / b;
        System.out.println(add.calculate(10, 2));
        System.out.println(subtract.calculate(10, 2));
        System.out.println(multiply.calculate(10, 2));
        System.out.println(divide.calculate(10, 2));
    }
}
