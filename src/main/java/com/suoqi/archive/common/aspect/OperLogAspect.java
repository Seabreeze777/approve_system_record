package com.suoqi.archive.common.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.suoqi.archive.common.security.SessionUser;
import com.suoqi.archive.common.security.UserContext;
import com.suoqi.archive.module.system.entity.SysOperLog;
import com.suoqi.archive.module.system.mapper.SysOperLogMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 操作日志切面
 *
 * @author shf
 * @since 2025-12-26
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class OperLogAspect {

    private final SysOperLogMapper operLogMapper;
    private final ObjectMapper objectMapper;

    /**
     * 方法执行成功后记录日志
     */
    @AfterReturning("@annotation(operLog)")
    public void doAfterReturning(JoinPoint joinPoint, OperLog operLog) {
        recordLog(joinPoint, operLog, null);
    }

    /**
     * 方法执行异常后记录日志
     */
    @AfterThrowing(value = "@annotation(operLog)", throwing = "e")
    public void doAfterThrowing(JoinPoint joinPoint, OperLog operLog, Exception e) {
        recordLog(joinPoint, operLog, e);
    }

    /**
     * 记录操作日志
     */
    private void recordLog(JoinPoint joinPoint, OperLog operLog, Exception e) {
        try {
            SessionUser user = UserContext.get();
            HttpServletRequest request = getRequest();

            SysOperLog logEntity = new SysOperLog();
            logEntity.setUserId(user != null ? user.getUserId() : null);
            logEntity.setRealName(user != null ? user.getRealName() : null);
            logEntity.setModule(operLog.module());
            logEntity.setActionType(operLog.actionType());
            logEntity.setContent(operLog.description());

            if (request != null) {
                logEntity.setMethod(joinPoint.getSignature().getDeclaringTypeName() + "." + joinPoint.getSignature().getName());
                logEntity.setRequestUrl(request.getRequestURI());
                logEntity.setIpAddr(getIpAddr(request));

                String params = getRequestParams(joinPoint);
                if (params != null && params.length() <= 2000) {
                    logEntity.setRequestParam(params);
                }
            }

            if (e != null) {
                logEntity.setStatus(0);
                String errorMsg = e.getMessage();
                if (errorMsg != null && errorMsg.length() > 2000) {
                    errorMsg = errorMsg.substring(0, 2000);
                }
                logEntity.setErrorMsg(errorMsg);
            } else {
                logEntity.setStatus(1);
            }

            logEntity.setOperTime(LocalDateTime.now());
            operLogMapper.insert(logEntity);

        } catch (Exception ex) {
            log.error("记录操作日志失败", ex);
        }
    }

    /**
     * 获取请求参数
     */
    private String getRequestParams(JoinPoint joinPoint) {
        try {
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            String[] paramNames = signature.getParameterNames();
            Object[] args = joinPoint.getArgs();

            if (paramNames == null || args == null) {
                return null;
            }

            Map<String, Object> params = new HashMap<>();
            for (int i = 0; i < paramNames.length; i++) {
                Object arg = args[i];
                if (arg instanceof MultipartFile) {
                    params.put(paramNames[i], "FILE");
                } else if (paramNames[i].toLowerCase().contains("password")) {
                    params.put(paramNames[i], "******");
                } else if (arg != null) {
                    params.put(paramNames[i], arg);
                }
            }

            return objectMapper.writeValueAsString(params);
        } catch (Exception e) {
            return null;
        }
    }

    private HttpServletRequest getRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attributes != null ? attributes.getRequest() : null;
    }

    private String getIpAddr(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }
}
