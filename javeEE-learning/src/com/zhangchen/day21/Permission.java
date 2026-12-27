package com.zhangchen.day21;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
public @interface Permission {
    String value();

    boolean required() default true;


}
