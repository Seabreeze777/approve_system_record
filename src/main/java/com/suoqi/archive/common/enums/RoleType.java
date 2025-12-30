package com.suoqi.archive.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用户角色类型枚举
 *
 * @author shf
 * @since 2025-12-26
 */
@Getter
@AllArgsConstructor
public enum RoleType {

    ADMIN("ADMIN", "系统管理员"),
    USER("USER", "普通办事员");

    private final String code;
    private final String name;

    public static boolean isAdmin(String code) {
        return ADMIN.code.equals(code);
    }
}
