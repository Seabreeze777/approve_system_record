package com.suoqi.archive.config.interceptor;

import com.suoqi.archive.common.security.SessionUser;
import com.suoqi.archive.common.security.UserContext;
import com.suoqi.archive.common.utils.JwtUtil;
import com.suoqi.archive.module.system.entity.SysUser;
import com.suoqi.archive.module.system.mapper.SysUserMapper;
import com.suoqi.archive.module.system.mapper.SysUserScopeMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 认证拦截器
 *
 * @author shf
 * @since 2025-12-26
 */
@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;
    private final SysUserMapper userMapper;
    private final SysUserScopeMapper userScopeMapper;
    private final ObjectMapper objectMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String token = extractToken(request);
        if (token == null || !jwtUtil.validateToken(token)) {
            sendUnauthorized(response);
            return false;
        }

        Long userId = jwtUtil.getUserIdFromToken(token);
        SysUser user = userMapper.selectById(userId);
        if (user == null || user.getIsDeleted() == 1) {
            sendUnauthorized(response);
            return false;
        }

        List<String> bizCodes = userScopeMapper.selectBizCodesByUserId(userId);

        SessionUser sessionUser = new SessionUser(
                user.getUserId(),
                user.getUsername(),
                user.getRealName(),
                user.getRoleType(),
                bizCodes
        );
        UserContext.set(sessionUser);

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        UserContext.clear();
    }

    private String extractToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        System.out.println("收到的Authorization头: [" + header + "]");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            System.out.println("提取的Token: [" + token + "]");
            return token;
        }
        return null;
    }

    private void sendUnauthorized(HttpServletResponse response) throws Exception {
        response.setStatus(401);
        response.setContentType("application/json;charset=UTF-8");
        Map<String, Object> result = new HashMap<>();
        result.put("code", 401);
        result.put("msg", "未登录或Token已过期");
        result.put("data", null);
        response.getWriter().write(objectMapper.writeValueAsString(result));
    }
}
