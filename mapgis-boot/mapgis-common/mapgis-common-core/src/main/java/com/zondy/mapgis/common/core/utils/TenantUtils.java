package com.zondy.mapgis.common.core.utils;

import com.zondy.mapgis.common.core.context.SecurityContextHolder;

/**
 * 多租户工具类
 *
 * @author xiongbo
 * @since 2023/10/20 15:56
 */
public class TenantUtils {
    /**
     * 使用指定租户，执行对应的逻辑
     * <p>
     * 执行完成后，还是会恢复回去
     *
     * @param tenantId 租户编号
     * @param runnable 逻辑
     */
    public static void execute(Long tenantId, Runnable runnable) {
        Long oldTenantId = SecurityContextHolder.getTenantId();
        try {
            SecurityContextHolder.setTenantId(String.valueOf(tenantId));
            // 执行逻辑
            runnable.run();
        } finally {
            SecurityContextHolder.setTenantId(String.valueOf(oldTenantId));
        }
    }
}
