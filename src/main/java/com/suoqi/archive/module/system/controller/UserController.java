package com.suoqi.archive.module.system.controller;

import com.suoqi.archive.common.api.PageResult;
import com.suoqi.archive.common.api.Result;
import com.suoqi.archive.common.aspect.OperLog;
import com.suoqi.archive.module.system.dto.UserCreateDTO;
import com.suoqi.archive.module.system.dto.UserUpdateDTO;
import com.suoqi.archive.module.system.service.UserService;
import com.suoqi.archive.module.system.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理控制器
 *
 * @author shf
 * @since 2025-12-26
 */
@Tag(name = "用户管理", description = "用户增删改查、状态管理、密码重置")
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "用户列表", description = "分页查询用户列表，支持关键词搜索")
    @GetMapping
    public Result<PageResult<UserVO>> list(
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "搜索关键词(用户名/姓名)") @RequestParam(required = false) String keyword) {
        return Result.success(userService.listUsers(page, size, keyword));
    }

    @Operation(summary = "创建用户", description = "新增系统用户")
    @PostMapping
    @OperLog(module = "USER", actionType = "CREATE", description = "新增用户")
    public Result<Long> create(@Valid @RequestBody UserCreateDTO dto) {
        return Result.success(userService.createUser(dto));
    }

    @Operation(summary = "更新用户", description = "编辑用户信息及权限")
    @PutMapping("/{userId}")
    @OperLog(module = "USER", actionType = "UPDATE", description = "编辑用户")
    public Result<Void> update(
            @Parameter(description = "用户ID") @PathVariable Long userId,
            @RequestBody UserUpdateDTO dto) {
        userService.updateUser(userId, dto);
        return Result.success();
    }

    @Operation(summary = "删除用户", description = "停用用户账号")
    @DeleteMapping("/{userId}")
    @OperLog(module = "USER", actionType = "DELETE", description = "删除用户")
    public Result<Void> delete(@Parameter(description = "用户ID") @PathVariable Long userId) {
        userService.updateStatus(userId, 1);
        return Result.success();
    }

    @Operation(summary = "重置密码", description = "将用户密码重置为默认值123456")
    @PutMapping("/{userId}/reset-password")
    @OperLog(module = "USER", actionType = "UPDATE", description = "重置密码")
    public Result<String> resetPassword(@Parameter(description = "用户ID") @PathVariable Long userId) {
        userService.resetPassword(userId);
        return Result.success("密码已重置为 123456");
    }
}
