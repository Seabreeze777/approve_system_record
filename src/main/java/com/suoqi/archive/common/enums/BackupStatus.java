package com.suoqi.archive.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 备份状态枚举
 *
 * @author shf
 * @since 2025-12-26
 */
@Getter
@AllArgsConstructor
public enum BackupStatus {

    RUNNING("RUNNING", "进行中"),
    SUCCESS("SUCCESS", "成功"),
    FAILED("FAILED", "失败");

    private final String code;
    private final String name;

    public static BackupStatus fromCode(String code) {
        for (BackupStatus status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        return null;
    }
}
