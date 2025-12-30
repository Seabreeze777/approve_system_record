package com.suoqi.archive.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.suoqi.archive.module.system.entity.SysUserScope;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 用户数据权限数据访问层
 * @author shf
 * @since 2025-12-26
 */
@Mapper
public interface SysUserScopeMapper extends BaseMapper<SysUserScope> {

    /**
     * 查询用户授权的业务代码列表
     * @param userId 用户ID
     * @return 业务代码列表
     */
    @Select("SELECT biz_code FROM sys_user_scope WHERE user_id = #{userId}")
    List<String> selectBizCodesByUserId(@Param("userId") Long userId);

    /**
     * 删除用户的所有权限
     *
     * @param userId 用户ID
     * @return 删除数量
     */
    @Delete("DELETE FROM sys_user_scope WHERE user_id = #{userId}")
    int deleteByUserId(@Param("userId") Long userId);

    /**
     * 批量插入用户权限
     *
     * @param userId   用户ID
     * @param bizCodes 业务代码列表
     */
    void batchInsert(@Param("userId") Long userId, @Param("bizCodes") List<String> bizCodes);
}
