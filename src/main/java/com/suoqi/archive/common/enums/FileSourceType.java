package com.suoqi.archive.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 文件来源类型枚举
 *
 * @author shf
 * @since 2025-12-26
 */
@Getter
@AllArgsConstructor
public enum FileSourceType {

    SCAN("SCAN", "高拍仪扫描"),
    WX("WX", "小程序同步"),
    IMPORT("IMPORT", "手动导入");

    private final String code;
    private final String name;
}
