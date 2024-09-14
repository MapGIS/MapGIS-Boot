package com.zondy.mapgis.common.mybatis;

import cn.hutool.core.util.ReflectUtil;
import com.baomidou.mybatisplus.core.plugins.IgnoreStrategy;
import com.baomidou.mybatisplus.core.plugins.InterceptorIgnoreHelper;

import java.util.function.Supplier;

/**
 * 租户插件管理类
 * Created on 2024/8/22
 *
 * @author Chelsea
 */
public class TenantManager {
    /**
     * 忽略租户插件
     *
     * @param supplier sql执行函数
     * @param <T>      执行结果类型
     * @return 执行结果
     */
    public static <T> T withoutTenantCondition(Supplier<T> supplier) {
        if (hasThreadLocalTenantLineIgnored()) {
            return supplier.get();
        }
        try {
            // 设置忽略租户插件
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
            return supplier.get();
        } finally {
            // 关闭忽略策略
            InterceptorIgnoreHelper.clearIgnoreStrategy();
        }
    }

    /**
     * 判断当前线程是否已设置了忽略
     * 解决一个线程中多层TenantManager.withoutTenantCondition嵌套调用时出现外层代码块忽略无效的问题
     * 如果当前线程已经设置过了，就不要再设置，如果再设置然后清除，导致清除后的代码就无法忽略租户
     *
     * @return 当前线程是否已设置了忽略
     */
    public static boolean hasThreadLocalTenantLineIgnored() {
        ThreadLocal<IgnoreStrategy> obj = (ThreadLocal<IgnoreStrategy>) ReflectUtil.getFieldValue(InterceptorIgnoreHelper.class, "IGNORE_STRATEGY_LOCAL");
        return obj != null && obj.get() != null && obj.get().getTenantLine();
    }

    /**
     * 忽略租户插件
     *
     * @param runnable sql执行函数
     */
    public static void withoutTenantCondition(Runnable runnable) {
        if (hasThreadLocalTenantLineIgnored()) {
            runnable.run();
        }
        try {
            // 设置忽略租户插件
            InterceptorIgnoreHelper.handle(IgnoreStrategy.builder().tenantLine(true).build());
            runnable.run();
        } finally {
            // 关闭忽略策略
            InterceptorIgnoreHelper.clearIgnoreStrategy();
        }
    }
}
