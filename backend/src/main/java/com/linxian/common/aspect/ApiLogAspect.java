package com.linxian.common.aspect;

import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * API 请求日志 AOP 切面。
 * 记录每个接口的：请求 IP、URI、方法、参数、耗时、响应状态。
 */
@Slf4j
@Aspect
@Component
public class ApiLogAspect {

    @Pointcut("execution(public * com.linxian.controller..*.*(..))")
    public void controllerPointcut() {
    }

    @Around("controllerPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        long startNanos = System.nanoTime();

        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        String uri = "unknown";
        String method = "unknown";
        String clientIp = "unknown";

        if (attrs != null) {
            HttpServletRequest req = attrs.getRequest();
            uri = req.getRequestURI();
            method = req.getMethod();
            clientIp = getClientIp(req);
        }

        // 提取参数（跳过 MultipartFile）
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String[] paramNames = signature.getParameterNames();
        Object[] args = joinPoint.getArgs();
        Map<String, Object> params = new HashMap<>();
        if (paramNames != null && args != null) {
            for (int i = 0; i < paramNames.length; i++) {
                if (args[i] instanceof MultipartFile) {
                    params.put(paramNames[i], "[FILE]");
                } else {
                    params.put(paramNames[i], args[i]);
                }
            }
        }

        String className = signature.getDeclaringType().getSimpleName();
        String methodName = signature.getName();

        // 执行目标方法
        Object result;
        try {
            result = joinPoint.proceed();
            long elapsed = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startNanos);
            // 成功日志仅记录摘要
            if (elapsed > 1000) {
                log.warn("[API] SLOW {}.{} | {} {} | {}ms | ip={}",
                        className, methodName, method, uri, elapsed, clientIp);
            } else {
                log.info("[API] {}.{} | {} {} | {}ms | ip={}",
                        className, methodName, method, uri, elapsed, clientIp);
            }
        } catch (Throwable t) {
            long elapsed = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startNanos);
            log.error("[API] ERROR {}.{} | {} {} | {}ms | ip={} | params={}",
                    className, methodName, method, uri, elapsed, clientIp, JSONUtil.toJsonStr(params), t);
            throw t;
        }

        return result;
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}
