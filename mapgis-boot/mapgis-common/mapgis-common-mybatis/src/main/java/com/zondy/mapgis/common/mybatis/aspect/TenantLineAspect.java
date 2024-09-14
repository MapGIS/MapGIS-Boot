package com.zondy.mapgis.common.mybatis.aspect;

import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;
import com.zondy.mapgis.common.mybatis.TenantManager;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * 租户插件切面
 * Created on 2024/8/27
 *
 * @author Chelsea
 */
@Aspect
@Component
public class TenantLineAspect {
    @Around("@annotation(com.zondy.mapgis.common.mybatis.annotation.IgnoreTenantLine) || @within(com.zondy.mapgis.common.mybatis.annotation.IgnoreTenantLine)")
    public Object ignoreTenantLine(ProceedingJoinPoint joinPoint) throws Throwable {
        if (TenantManager.hasThreadLocalTenantLineIgnored()) {
            return joinPoint.proceed();
        }
        try {
            // 设置忽略租户插件
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
            return joinPoint.proceed();
        } finally {
            // 关闭忽略策略
            InterceptorIgnoreHelper.clearIgnoreStrategy();
        }
    }
}
