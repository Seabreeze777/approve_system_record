package com.suoqi.archive.module.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 业务类型请求对象
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@Schema(description = "业务类型请求")
public class BizTypeDTO {

    @Schema(description = "业务代码", example = "FOOD_LIC")
    @NotBlank(message = "业务代码不能为空")
    private String code;

    @Schema(description = "业务名称", example = "食品经营许可")
    @NotBlank(message = "业务名称不能为空")
    private String name;

    @Schema(description = "命名规则模板", example = "{CASE}_{TAG}_{DATE}")
    private String namingRule = "{CASE}_{TAG}_{DATE}";

    @Schema(description = "存储路径", example = "D:/archive/food/")
    private String storagePath;

    @Schema(description = "排序序号", example = "1")
    private Integer sortOrder = 0;
}
