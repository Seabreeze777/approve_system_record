package com.suoqi.archive.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 业务类型配置表
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@TableName("sys_biz_type")
@Schema(description = "业务类型")
public class SysBizType {

    @TableId(type = IdType.AUTO)
    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "业务代码", example = "FOOD_LIC")
    private String code;

    @Schema(description = "业务名称", example = "食品经营许可")
    private String name;

    @Schema(description = "命名规则模板", example = "{CASE}_{TAG}_{DATE}")
    private String namingRule;

    @Schema(description = "存储路径", example = "D:/archive/food/")
    private String storagePath;

    @Schema(description = "排序序号")
    private Integer sortOrder;
}
