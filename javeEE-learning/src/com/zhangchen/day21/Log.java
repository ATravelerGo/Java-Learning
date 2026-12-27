package com.zhangchen.day21;


import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
public @interface Log {
    String value() default "默认操作";

    boolean enabled() default true;
}
