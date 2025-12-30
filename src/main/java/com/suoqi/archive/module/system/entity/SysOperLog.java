package com.suoqi.archive.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 操作日志表
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@TableName("sys_oper_log")
@Schema(description = "操作日志")
public class SysOperLog {

    @TableId(type = IdType.AUTO)
    @Schema(description = "日志ID")
    private Long logId;

    @Schema(description = "操作人ID")
    private Long userId;

    @Schema(description = "操作人姓名")
    private String realName;

    @Schema(description = "操作模块", example = "USER")
    private String module;

    @Schema(description = "操作类型", example = "CREATE")
    private String actionType;

    @Schema(description = "操作内容")
    private String content;

    @Schema(description = "请求方法")
    private String method;

    @Schema(description = "请求URL")
    private String requestUrl;

    @Schema(description = "请求参数")
    private String requestParam;

    @Schema(description = "操作IP")
    private String ipAddr;

    @Schema(description = "操作状态(0-失败,1-成功)")
    private Integer status;

    @Schema(description = "错误信息")
    private String errorMsg;

    @Schema(description = "操作时间")
    private LocalDateTime operTime;
}
