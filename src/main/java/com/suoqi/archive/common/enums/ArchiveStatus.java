package com.suoqi.archive.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 案卷归档状态枚举
 *
 * @author shf
 * @since 2025-12-26
 */
@Getter
@AllArgsConstructor
public enum ArchiveStatus {

    COLLECTING(0, "收集中"),
    ARCHIVED(1, "已归档");

    private final Integer code;
    private final String name;
}
