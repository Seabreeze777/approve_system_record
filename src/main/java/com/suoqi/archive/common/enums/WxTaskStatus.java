package com.suoqi.archive.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 小程序任务状态枚举
 *
 * @author shf
 * @since 2025-12-26
 */
@Getter
@AllArgsConstructor
public enum WxTaskStatus {

    PENDING(0, "待处理"),
    ARCHIVED(1, "已归档"),
    IGNORED(2, "已忽略");

    private final Integer code;
    private final String name;

    public static boolean isPending(Integer code) {
        return PENDING.code.equals(code);
    }
}
