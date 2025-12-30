package com.suoqi.archive.module.system.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户基础表
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@TableName("sys_user")
public class SysUser {

    /** 用户ID (主键) */
    @TableId(type = IdType.AUTO)
    private Long userId;

    /** 登录用户名 (唯一) */
    private String username;

    /** 密码 (BCrypt加密存储) */
    private String password;

    /** 真实姓名 */
    private String realName;

    /** 角色类型 (ADMIN-管理员, USER-普通办事员) */
    private String roleType;

    /** 所属部门 */
    private String department;

    /** 联系电话 */
    private String phone;

    /** 是否删除 (0-正常, 1-已删除) */
    @TableLogic
    private Integer isDeleted;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}
