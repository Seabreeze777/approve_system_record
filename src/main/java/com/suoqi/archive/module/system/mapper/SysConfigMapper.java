package com.suoqi.archive.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.suoqi.archive.module.system.entity.SysConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 系统配置Mapper
 *
 * @author shf
 * @since 2025-12-26
 */
@Mapper
public interface SysConfigMapper extends BaseMapper<SysConfig> {

    /**
     * 根据配置键查询
     */
    @Select("SELECT * FROM sys_config WHERE config_key = #{configKey}")
    SysConfig selectByKey(@Param("configKey") String configKey);
}
