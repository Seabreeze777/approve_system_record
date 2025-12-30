package com.suoqi.archive.common.aspect;

import java.lang.annotation.*;

/**
 * 操作日志注解
 *
 * @author shf
 * @since 2025-12-26
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface OperLog {

    /** 模块名称 */
    String module();

    /** 操作类型 */
    String actionType();

    /** 操作描述 */
    String description() default "";
}
