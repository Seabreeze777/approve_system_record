package com.suoqi.archive.module.system.service;

import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.suoqi.archive.common.api.PageResult;
import com.suoqi.archive.common.enums.RoleType;
import com.suoqi.archive.common.exception.BizException;
import com.suoqi.archive.module.system.converter.UserConverter;
import com.suoqi.archive.module.system.dto.UserCreateDTO;
import com.suoqi.archive.module.system.dto.UserUpdateDTO;
import com.suoqi.archive.module.system.entity.SysUser;
import com.suoqi.archive.module.system.entity.SysUserScope;
import com.suoqi.archive.module.system.mapper.SysUserMapper;
import com.suoqi.archive.module.system.mapper.SysUserScopeMapper;
import com.suoqi.archive.module.system.vo.UserVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 用户管理服务
 *
 * @author shf
 * @since 2025-12-26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private static final String DEFAULT_PASSWORD = "123456";

    private final SysUserMapper userMapper;
    private final SysUserScopeMapper userScopeMapper;
    private final UserConverter userConverter;

    /**
     * 分页查询用户列表
     */
    public PageResult<UserVO> listUsers(int page, int size, String keyword) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w
                    .like(SysUser::getUsername, keyword)
                    .or()
                    .like(SysUser::getRealName, keyword)
            );
        }
        wrapper.orderByAsc(SysUser::getUserId);

        Page<SysUser> pageResult = userMapper.selectPage(new Page<>(page, size), wrapper);

        List<UserVO> voList = pageResult.getRecords().stream()
                .map(this::enrichUserVO)
                .toList();

        return PageResult.of(pageResult.getTotal(), voList);
    }

    /**
     * 新增用户
     */
    @Transactional(rollbackFor = Exception.class)
    public Long createUser(UserCreateDTO dto) {
        if (userMapper.selectByUsername(dto.getUsername()) != null) {
            throw new BizException("用户名已存在");
        }

        SysUser user = userConverter.toEntity(dto);
        user.setPassword(BCrypt.hashpw(dto.getPassword() != null ? dto.getPassword() : DEFAULT_PASSWORD));
        user.setIsDeleted(0);
        user.setCreateTime(LocalDateTime.now());

        userMapper.insert(user);
        saveBizCodes(user.getUserId(), dto.getBizCodes());

        log.info("新增用户成功: {} (ID: {})", user.getRealName(), user.getUserId());
        return user.getUserId();
    }

    /**
     * 更新用户信息及权限
     */
    @Transactional(rollbackFor = Exception.class)
    public void updateUser(Long userId, UserUpdateDTO dto) {
        SysUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BizException("用户不存在");
        }

        if (StringUtils.hasText(dto.getRealName())) {
            user.setRealName(dto.getRealName());
            userMapper.updateById(user);
        }

        if (dto.getBizCodes() != null) {
            userScopeMapper.deleteByUserId(userId);
            saveBizCodes(userId, dto.getBizCodes());
        }

        log.info("更新用户成功: {} (ID: {})", user.getRealName(), userId);
    }

    /**
     * 更新用户状态
     */
    public void updateStatus(Long userId, Integer isDeleted) {
        SysUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BizException("用户不存在");
        }

        if (RoleType.isAdmin(user.getRoleType())) {
            throw new BizException("不能停用管理员账号");
        }

        user.setIsDeleted(isDeleted);
        userMapper.updateById(user);

        log.info("更新用户状态: {} -> {} (ID: {})", user.getRealName(), isDeleted == 1 ? "停用" : "启用", userId);
    }

    /**
     * 重置用户密码
     */
    public void resetPassword(Long userId) {
        SysUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BizException("用户不存在");
        }

        user.setPassword(BCrypt.hashpw(DEFAULT_PASSWORD));
        userMapper.updateById(user);

        log.info("重置用户密码: {} (ID: {})", user.getRealName(), userId);
    }

    private void saveBizCodes(Long userId, List<String> bizCodes) {
        if (bizCodes == null || bizCodes.isEmpty()) {
            return;
        }
        for (String code : bizCodes) {
            SysUserScope scope = new SysUserScope();
            scope.setUserId(userId);
            scope.setBizCode(code);
            userScopeMapper.insert(scope);
        }
    }

    private UserVO enrichUserVO(SysUser user) {
        UserVO vo = userConverter.toVO(user);
        vo.setBizScope(userScopeMapper.selectBizCodesByUserId(user.getUserId()));
        return vo;
    }
}
