package com.example.aspect;

import com.example.annotation.Log;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
@Slf4j
public class LogAspect {

    @Autowired
    private ObjectMapper objectMapper;

    @Pointcut("@annotation(com.example.annotation.Log)")
    public void logPointcut() {}

    @Around("logPointcut()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        long beginTime = System.currentTimeMillis();
        Object result = null;
        Exception exception = null;

        try {
            result = point.proceed();
            return result;
        } catch (Exception e) {
            exception = e;
            throw e;
        } finally {
            long time = System.currentTimeMillis() - beginTime;
            recordLog(point, time, result, exception);
        }
    }

    private void recordLog(ProceedingJoinPoint joinPoint, long time, Object result, Exception exception) {
        try {
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            Method method = signature.getMethod();
            Log logAnnotation = method.getAnnotation(Log.class);

            HttpServletRequest request = getRequest();
            String ip = getIp(request);
            String username = getUsername(request);
            String className = joinPoint.getTarget().getClass().getSimpleName();
            String methodName = signature.getName();
            String module = logAnnotation.module();
            String operation = logAnnotation.operation().isEmpty() ? logAnnotation.value() : logAnnotation.operation();

            Object[] args = joinPoint.getArgs();
            String params = getParams(args);

            String resultStr = result != null ? objectMapper.writeValueAsString(result) : "null";
            if (resultStr.length() > 500) {
                resultStr = resultStr.substring(0, 500) + "...";
            }

            String status = exception == null ? "成功" : "失败";
            String errorMsg = exception != null ? exception.getMessage() : "";

            String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            log.info("\n==================== 操作日志 ====================");
            log.info("时间: {}", now);
            log.info("操作人: {}", username);
            log.info("IP地址: {}", ip);
            log.info("模块: {}", module);
            log.info("操作: {}", operation);
            log.info("类名: {}", className);
            log.info("方法: {}", methodName);
            log.info("参数: {}", params);
            log.info("状态: {}", status);
            log.info("耗时: {} ms", time);
            if (exception != null) {
                log.info("错误: {}", errorMsg);
            }
            log.info("================================================");

        } catch (Exception e) {
            log.error("记录日志异常: {}", e.getMessage());
        }
    }

    private HttpServletRequest getRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attributes != null ? attributes.getRequest() : null;
    }

    private String getIp(HttpServletRequest request) {
        if (request == null) return "unknown";
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }

    private String getUsername(HttpServletRequest request) {
        if (request == null) return "匿名";
        Object userId = request.getAttribute("userId");
        Object username = request.getAttribute("username");
        if (username != null) {
            return username.toString();
        }
        return "匿名";
    }

    private String getParams(Object[] args) {
        if (args == null || args.length == 0) {
            return "无";
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (Object arg : args) {
                if (arg != null) {
                    String argStr = objectMapper.writeValueAsString(arg);
                    if (argStr.length() > 200) {
                        argStr = argStr.substring(0, 200) + "...";
                    }
                    sb.append(argStr).append("; ");
                }
            }
            return sb.length() > 0 ? sb.toString() : "无";
        } catch (Exception e) {
            return "解析失败";
        }
    }
}
