package com.suoqi.archive.module.system.controller;

import com.suoqi.archive.common.api.Result;
import com.suoqi.archive.common.aspect.OperLog;
import com.suoqi.archive.module.system.dto.LoginDTO;
import com.suoqi.archive.module.system.service.AuthService;
import com.suoqi.archive.module.system.vo.UserInfoVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 认证控制器
 *
 * @author shf
 * @since 2025-12-26
 */
@Tag(name = "认证管理", description = "用户登录、获取信息、修改密码等")
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "用户登录", description = "验证用户名密码，返回JWT Token")
    @PostMapping("/login")
    public Result<String> login(@Valid @RequestBody LoginDTO dto) {
        String token = authService.login(dto);
        return Result.success(token);
    }

    @Operation(summary = "获取当前用户信息", description = "返回用户基本信息和业务权限范围")
    @GetMapping("/info")
    public Result<UserInfoVO> info() {
        return Result.success(authService.getCurrentUserInfo());
    }

    @Operation(summary = "修改密码", description = "验证原密码后修改新密码")
    @PutMapping("/password")
    @OperLog(module = "AUTH", actionType = "UPDATE", description = "修改密码")
    public Result<Void> changePassword(@RequestBody Map<String, String> params) {
        authService.changePassword(params.get("oldPassword"), params.get("newPassword"));
        return Result.success();
    }

    @Operation(summary = "退出登录", description = "JWT无状态，客户端删除Token即可")
    @PostMapping("/logout")
    @OperLog(module = "AUTH", actionType = "LOGOUT", description = "退出登录")
    public Result<Void> logout() {
        return Result.success();
    }
}
