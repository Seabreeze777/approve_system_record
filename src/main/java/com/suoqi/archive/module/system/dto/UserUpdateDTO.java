package com.suoqi.archive.module.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 用户更新请求对象
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@Schema(description = "用户更新参数")
public class UserUpdateDTO {

    @Schema(description = "真实姓名")
    private String realName;

    @Schema(description = "业务权限代码列表", example = "[\"food_license\", \"drug_permit\"]")
    private List<String> bizCodes;
}
