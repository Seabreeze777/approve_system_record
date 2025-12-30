package com.suoqi.archive.module.system.controller;

import com.suoqi.archive.common.api.Result;
import com.suoqi.archive.module.system.dto.BizTypeDTO;
import com.suoqi.archive.module.system.entity.SysBizType;
import com.suoqi.archive.module.system.service.BizTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 业务类型管理控制器
 *
 * @author shf
 * @since 2025-12-26
 */
@Tag(name = "业务类型管理", description = "业务类型配置，包括命名规则和存储路径设置")
@RestController
@RequestMapping("/api/v1/biz-types")
@RequiredArgsConstructor
public class BizTypeController {

    private final BizTypeService bizTypeService;

    /**
     * 获取所有业务类型列表
     */
    @Operation(summary = "获取业务类型列表", description = "返回所有业务类型，按排序字段升序")
    @GetMapping
    public Result<List<SysBizType>> list() {
        return Result.success(bizTypeService.listAll());
    }

    /**
     * 新增业务类型
     */
    @Operation(summary = "新增业务类型", description = "创建新的业务类型配置")
    @PostMapping
    public Result<Long> create(@Valid @RequestBody BizTypeDTO dto) {
        return Result.success(bizTypeService.create(dto));
    }

    /**
     * 更新业务类型
     */
    @Operation(summary = "更新业务类型", description = "更新业务类型信息，业务代码不可修改")
    @PutMapping("/{id}")
    public Result<Void> update(
            @Parameter(description = "业务类型ID") @PathVariable Long id,
            @RequestBody BizTypeDTO dto) {
        bizTypeService.update(id, dto);
        return Result.success();
    }

    /**
     * 删除业务类型
     */
    @Operation(summary = "删除业务类型", description = "删除业务类型，如有关联案卷则不允许删除")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@Parameter(description = "业务类型ID") @PathVariable Long id) {
        bizTypeService.delete(id);
        return Result.success();
    }
}
