package com.suoqi.archive.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.suoqi.archive.module.system.entity.SysBizType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 业务类型Mapper
 *
 * @author shf
 * @since 2025-12-26
 */
@Mapper
public interface SysBizTypeMapper extends BaseMapper<SysBizType> {

    /**
     * 根据业务代码查询
     */
    @Select("SELECT * FROM sys_biz_type WHERE code = #{code}")
    SysBizType selectByCode(@Param("code") String code);

    /**
     * 查询所有启用的业务类型
     */
    @Select("SELECT * FROM sys_biz_type ORDER BY sort_order ASC")
    List<SysBizType> selectAllEnabled();

    /**
     * 检查业务类型下是否有案卷
     */
    @Select("SELECT COUNT(*) FROM biz_case WHERE biz_code = #{bizCode}")
    int countCasesByBizCode(@Param("bizCode") String bizCode);
}
