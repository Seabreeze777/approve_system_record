package com.suoqi.archive.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 操作模块枚举
 *
 * @author shf
 * @since 2025-12-26
 */
@Getter
@AllArgsConstructor
public enum OperModule {

    AUTH("AUTH", "认证管理"),
    USER("USER", "用户管理"),
    CASE("CASE", "案卷管理"),
    FILE("FILE", "文件管理"),
    SYNC("SYNC", "小程序同步"),
    CONFIG("CONFIG", "系统配置"),
    DICT("DICT", "数据字典"),
    BACKUP("BACKUP", "备份管理");

    private final String code;
    private final String name;
}
