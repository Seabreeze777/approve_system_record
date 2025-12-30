package com.suoqi.archive.module.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

/**
 * 用户创建请求对象
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@Schema(description = "用户创建参数")
public class UserCreateDTO {

    @Schema(description = "登录用户名", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户名不能为空")
    private String username;

    @Schema(description = "真实姓名", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "姓名不能为空")
    private String realName;

    @Schema(description = "初始密码", defaultValue = "123456")
    private String password = "123456";

    @Schema(description = "角色类型", defaultValue = "USER", example = "ADMIN/USER")
    private String roleType = "USER";

    @Schema(description = "业务权限代码列表", example = "[\"food_license\", \"drug_permit\"]")
    private List<String> bizCodes;
}
