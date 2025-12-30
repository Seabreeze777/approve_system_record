package com.suoqi.archive.module.system.converter;

import com.suoqi.archive.module.system.dto.UserCreateDTO;
import com.suoqi.archive.module.system.entity.SysUser;
import com.suoqi.archive.module.system.vo.UserInfoVO;
import com.suoqi.archive.module.system.vo.UserVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 用户对象转换器
 * @author shf
 * @since 2025-12-26
 */
@Mapper(componentModel = "spring")
public interface UserConverter {

    UserConverter INSTANCE = Mappers.getMapper(UserConverter.class);

    /**
     * @param entity 用户实体
     * @return 用户VO
     */
    @Mapping(target = "bizScope", ignore = true)
    UserVO toVO(SysUser entity);

    /**
     * @param entity 用户实体
     * @return 用户信息VO
     */
    @Mapping(target = "bizScope", ignore = true)
    UserInfoVO toInfoVO(SysUser entity);

    /**
     * @param dto 创建DTO
     * @return 用户实体
     */
    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    SysUser toEntity(UserCreateDTO dto);

    /**
     * @param entities 实体列表
     * @return VO列表
     */
    List<UserVO> toVOList(List<SysUser> entities);
}
