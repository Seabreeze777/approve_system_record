package com.suoqi.archive.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.suoqi.archive.module.system.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 用户数据访问层
 *
 * @author shf
 * @since 2025-12-26
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

    /**
     * 根据用户名查询用户 (排除已删除)
     * @param username 用户名
     * @return 用户实体w
     */
    @Select("SELECT * FROM sys_user WHERE username = #{username} AND is_deleted = 0")
    SysUser selectByUsername(String username);
}
