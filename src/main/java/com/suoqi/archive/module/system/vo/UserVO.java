package com.suoqi.archive.module.system.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 用户列表视图对象
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@Schema(description = "用户信息")
public class UserVO {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "登录用户名")
    private String username;

    @Schema(description = "真实姓名")
    private String realName;

    @Schema(description = "角色类型", example = "ADMIN/USER")
    private String roleType;

    @Schema(description = "业务权限范围")
    private List<String> bizScope;

    @Schema(description = "是否停用", example = "0-正常, 1-停用")
    private Integer isDeleted;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
