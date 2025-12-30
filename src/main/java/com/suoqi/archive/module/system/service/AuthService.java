package com.suoqi.archive.module.system.service;

import cn.hutool.crypto.digest.BCrypt;
import com.suoqi.archive.common.exception.BizException;
import com.suoqi.archive.common.security.UserContext;
import com.suoqi.archive.common.utils.JwtUtil;
import com.suoqi.archive.module.system.converter.UserConverter;
import com.suoqi.archive.module.system.dto.LoginDTO;
import com.suoqi.archive.module.system.entity.SysUser;
import com.suoqi.archive.module.system.mapper.SysUserMapper;
import com.suoqi.archive.module.system.mapper.SysUserScopeMapper;
import com.suoqi.archive.module.system.vo.UserInfoVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 认证服务
 * @author shf
 * @since 2025-12-26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final SysUserMapper userMapper;
    private final SysUserScopeMapper userScopeMapper;
    private final JwtUtil jwtUtil;
    private final UserConverter userConverter;

    /**
     * 用户登录
     * @param dto 登录请求参数
     * @return JWT Token
     * @throws BizException 用户名或密码错误时抛出
     */
    public String login(LoginDTO dto) {
        log.info("用户登录尝试: {}", dto.getUsername());

        // 查询用户
        SysUser user = userMapper.selectByUsername(dto.getUsername());
        if (user == null) {
            log.warn("登录失败: 用户不存在 - {}", dto.getUsername());
            throw new BizException("用户名或密码错误");
        }

        // 密码校验 (BCrypt加密比对)
        if (!BCrypt.checkpw(dto.getPassword(), user.getPassword())) {
            log.warn("登录失败: 密码错误 - {}", dto.getUsername());
            throw new BizException("用户名或密码错误");
        }

        log.info("用户登录成功: {} (ID: {})", user.getRealName(), user.getUserId());
        return jwtUtil.generateToken(user.getUserId(), user.getUsername());
    }

    /**
     * 获取当前登录用户信息
     *
     * @return 用户信息VO
     * @throws BizException 用户不存在时抛出
     */
    public UserInfoVO getCurrentUserInfo() {
        Long userId = UserContext.getUserId();
        SysUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BizException(401, "用户不存在");
        }

        // 使用 MapStruct 转换
        UserInfoVO vo = userConverter.toInfoVO(user);

        // 查询数据权限范围
        List<String> bizCodes = userScopeMapper.selectBizCodesByUserId(userId);
        vo.setBizScope(bizCodes);

        return vo;
    }

    /**
     * 修改密码
     *
     * @param oldPassword 原密码
     * @param newPassword 新密码
     * @throws BizException 原密码错误时抛出
     */
    public void changePassword(String oldPassword, String newPassword) {
        Long userId = UserContext.getUserId();
        SysUser user = userMapper.selectById(userId);

        // 验证原密码
        if (!BCrypt.checkpw(oldPassword, user.getPassword())) {
            throw new BizException("原密码错误");
        }

        // 更新新密码
        user.setPassword(BCrypt.hashpw(newPassword));
        userMapper.updateById(user);

        log.info("用户修改密码成功: {} (ID: {})", user.getRealName(), userId);
    }
}
