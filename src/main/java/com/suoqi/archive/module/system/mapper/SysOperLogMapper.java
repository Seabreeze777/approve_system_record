package com.suoqi.archive.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.suoqi.archive.module.system.entity.SysOperLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 操作日志Mapper
 *
 * @author shf
 * @since 2025-12-26
 */
@Mapper
public interface SysOperLogMapper extends BaseMapper<SysOperLog> {
}
