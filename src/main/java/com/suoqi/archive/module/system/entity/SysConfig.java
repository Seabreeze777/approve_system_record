package com.suoqi.archive.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 系统配置表
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@TableName("sys_config")
@Schema(description = "系统配置")
public class SysConfig {

    @TableId(type = IdType.AUTO)
    @Schema(description = "配置ID")
    private Integer configId;

    @Schema(description = "配置键", example = "storage.root")
    private String configKey;

    @Schema(description = "配置值", example = "D:/archive_data/")
    private String configValue;

    @Schema(description = "配置名称", example = "主存储路径")
    private String configName;

    @Schema(description = "是否系统内置(1-是,0-否)")
    private Integer isSystem;
}
