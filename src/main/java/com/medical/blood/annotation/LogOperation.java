package com.medical.blood.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// 标记该注解用于方法
@Target(ElementType.METHOD)
// 标记注解在运行时保留（可通过反射获取）
@Retention(RetentionPolicy.RUNTIME)
public @interface LogOperation {
    // 操作类型（如“登录”“预约”）
    String type();
    // 操作描述（如“用户查询检测结果”）
    String content();
}