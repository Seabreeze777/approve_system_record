package com.suoqi.archive.module.system.controller;

import com.suoqi.archive.common.api.Result;
import com.suoqi.archive.module.system.entity.SysDictData;
import com.suoqi.archive.module.system.service.DictService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 数据字典控制器
 *
 * @author shf
 * @since 2025-12-26
 */
@Tag(name = "数据字典", description = "数据字典管理，如文件标签等下拉选项")
@RestController
@RequestMapping("/api/v1/dicts")
@RequiredArgsConstructor
public class DictController {

    private final DictService dictService;

    /**
     * 根据字典类型获取字典数据
     */
    @Operation(summary = "获取字典数据", description = "根据字典类型获取字典列表")
    @GetMapping("/{dictType}")
    public Result<List<SysDictData>> listByType(
            @Parameter(description = "字典类型", example = "file_tag") @PathVariable String dictType) {
        return Result.success(dictService.listByType(dictType));
    }

    /**
     * 新增字典数据
     */
    @Operation(summary = "新增字典数据", description = "创建新的字典项")
    @PostMapping
    public Result<Long> create(@RequestBody SysDictData dict) {
        return Result.success(dictService.create(dict));
    }

    /**
     * 更新字典数据
     */
    @Operation(summary = "更新字典数据", description = "更新字典项信息")
    @PutMapping("/{dictCode}")
    public Result<Void> update(
            @Parameter(description = "字典ID") @PathVariable Long dictCode,
            @RequestBody SysDictData dict) {
        dictService.update(dictCode, dict);
        return Result.success();
    }

    /**
     * 删除字典数据
     */
    @Operation(summary = "删除字典数据", description = "删除指定字典项")
    @DeleteMapping("/{dictCode}")
    public Result<Void> delete(@Parameter(description = "字典ID") @PathVariable Long dictCode) {
        dictService.delete(dictCode);
        return Result.success();
    }
}
