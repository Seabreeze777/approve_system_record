package com.suoqi.archive.module.system.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.suoqi.archive.common.api.PageResult;
import com.suoqi.archive.module.system.entity.SysOperLog;
import com.suoqi.archive.module.system.mapper.SysOperLogMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 操作日志服务
 *
 * @author shf
 * @since 2025-12-26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class LogService {

    private final SysOperLogMapper logMapper;

    /**
     * 分页查询操作日志
     *
     * @param page       页码
     * @param size       每页数量
     * @param userId     操作人ID
     * @param module     模块名称
     * @param actionType 操作类型
     * @param startTime  开始时间
     * @param endTime    结束时间
     * @return 分页结果
     */
    public PageResult<SysOperLog> listLogs(int page, int size, Long userId,
                                           String module, String actionType,
                                           String startTime, String endTime) {

        LambdaQueryWrapper<SysOperLog> wrapper = new LambdaQueryWrapper<>();

        if (userId != null) {
            wrapper.eq(SysOperLog::getUserId, userId);
        }
        if (StringUtils.hasText(module)) {
            wrapper.eq(SysOperLog::getModule, module);
        }
        if (StringUtils.hasText(actionType)) {
            wrapper.eq(SysOperLog::getActionType, actionType);
        }
        if (StringUtils.hasText(startTime)) {
            LocalDateTime start = LocalDate.parse(startTime).atStartOfDay();
            wrapper.ge(SysOperLog::getOperTime, start);
        }
        if (StringUtils.hasText(endTime)) {
            LocalDateTime end = LocalDate.parse(endTime).atTime(LocalTime.MAX);
            wrapper.le(SysOperLog::getOperTime, end);
        }

        wrapper.orderByDesc(SysOperLog::getOperTime);

        Page<SysOperLog> pageResult = logMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(pageResult.getTotal(), pageResult.getRecords());
    }
}
