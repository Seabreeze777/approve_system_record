package com.suoqi.archive.module.system.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

/**
 * 用户数据权限关联表
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@TableName("sys_user_scope")
public class SysUserScope {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户ID */
    private Long userId;

    /** 业务类型代码 */
    private String bizCode;
}
