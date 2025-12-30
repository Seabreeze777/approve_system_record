package com.suoqi.archive.module.system.controller;

import com.suoqi.archive.common.api.PageResult;
import com.suoqi.archive.common.api.Result;
import com.suoqi.archive.module.system.entity.SysOperLog;
import com.suoqi.archive.module.system.service.LogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 操作日志控制器
 *
 * @author shf
 * @since 2025-12-26
 */
@Tag(name = "操作日志", description = "系统操作日志查询")
@RestController
@RequestMapping("/api/v1/logs")
@RequiredArgsConstructor
public class LogController {

    private final LogService logService;

    /**
     * 分页查询操作日志
     */
    @Operation(summary = "查询操作日志", description = "支持按操作人、模块、类型、时间范围筛选")
    @GetMapping
    public Result<PageResult<SysOperLog>> list(
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "操作人ID") @RequestParam(required = false) Long userId,
            @Parameter(description = "模块名称") @RequestParam(required = false) String module,
            @Parameter(description = "操作类型") @RequestParam(required = false) String actionType,
            @Parameter(description = "开始时间(yyyy-MM-dd)") @RequestParam(required = false) String startTime,
            @Parameter(description = "结束时间(yyyy-MM-dd)") @RequestParam(required = false) String endTime) {
        return Result.success(logService.listLogs(page, size, userId, module, actionType, startTime, endTime));
    }
}
