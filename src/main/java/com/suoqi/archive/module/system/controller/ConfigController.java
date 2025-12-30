package com.suoqi.archive.module.system.controller;

import com.suoqi.archive.common.api.Result;
import com.suoqi.archive.module.system.entity.SysConfig;
import com.suoqi.archive.module.system.service.ConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 系统配置控制器
 *
 * @author shf
 * @since 2025-12-26
 */
@Tag(name = "系统配置", description = "系统参数配置管理")
@RestController
@RequestMapping("/api/v1/configs")
@RequiredArgsConstructor
public class ConfigController {

    private final ConfigService configService;

    /**
     * 获取所有配置项
     */
    @Operation(summary = "获取配置列表", description = "返回所有系统配置项")
    @GetMapping
    public Result<List<SysConfig>> list() {
        return Result.success(configService.listAll());
    }

    /**
     * 更新配置项
     */
    @Operation(summary = "更新配置项", description = "根据配置键更新配置值")
    @PutMapping("/{configKey}")
    public Result<Void> update(
            @Parameter(description = "配置键") @PathVariable String configKey,
            @RequestBody Map<String, String> params) {
        configService.updateValue(configKey, params.get("configValue"));
        return Result.success();
    }
}
