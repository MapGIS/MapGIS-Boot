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
     * 临时设置租户，执行对应的逻辑
     * <p>
     * 执行完成后，清除临时租户设置
     *
     * @param tenantId 租户编号
     * @param runnable 逻辑
     */
    public static void execute(Long tenantId, Runnable runnable) {
        try {
            SecurityContextHolder.setTempTenantId(String.valueOf(tenantId));
            // 执行逻辑
            runnable.run();
        } finally {
            SecurityContextHolder.clearTempTenantId();
        }
    }
}
