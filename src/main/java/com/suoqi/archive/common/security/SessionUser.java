package com.suoqi.archive.common.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 当前登录用户信息载体
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionUser {

    private Long userId;
    private String username;
    private String realName;
    private String roleType;
    private List<String> allowedBizCodes;

    public boolean isAdmin() {
        return "ADMIN".equals(roleType);
    }
}
