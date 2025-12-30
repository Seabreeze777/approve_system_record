package com.suoqi.archive.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 数据字典表
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@TableName("sys_dict_data")
@Schema(description = "字典数据")
public class SysDictData {

    @TableId(type = IdType.AUTO)
    @Schema(description = "字典ID")
    private Long dictCode;

    @Schema(description = "字典类型", example = "file_tag")
    private String dictType;

    @Schema(description = "字典标签", example = "营业执照")
    private String dictLabel;

    @Schema(description = "字典值", example = "license")
    private String dictValue;

    @Schema(description = "排序序号")
    private Integer sort;

    @Schema(description = "状态(1-启用,0-禁用)")
    private Integer status;
}
