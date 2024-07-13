package com.zondy.mapgis.common.mybatis.handler;

import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.zondy.mapgis.common.mybatis.config.properties.TenantProperties;
import com.zondy.mapgis.common.security.utils.SecurityUtils;
import lombok.AllArgsConstructor;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.LongValue;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * 租户处理器
 *
 * @author xiongbo
 * @since 2023/10/19 14:43
 */
@AllArgsConstructor
public class AppTenantLineHandler implements TenantLineHandler {
    @Autowired
    private TenantProperties properties;

    /**
     * 获取租户ID
     *
     * @return 租户ID
     */
    @Override
    public Expression getTenantId() {
        return new LongValue(SecurityUtils.getTenantId());
    }

    /**
     * 获取租户字段名称
     *
     * @return 租户字段名称
     */
    @Override
    public String getTenantIdColumn() {
        return properties.getColumn();
    }

    /**
     * 过滤租户表
     *
     * @param tableName 表名
     * @return 是否忽略, true:表示忽略，false:需要解析并拼接多租户条件
     */
    @Override
    public boolean ignoreTable(String tableName) {
        return properties.getIgnoreTables().contains(tableName);
    }

    /**
     * 是否是共享表
     *
     * @param tableName 表名
     * @return 是否共享
     */
    public boolean sharedTable(String tableName) {
        return properties.getSharedTables().stream().filter(sharedTable -> sharedTable.getName().equals(tableName)).findAny().isPresent();
    }

    /**
     * 获取共享表对象
     *
     * @param tableName
     * @return
     */
    public TenantProperties.SharedTable getSharedTable(String tableName) {
        return properties.getSharedTables().stream().filter(sharedTable -> sharedTable.getName().equals(tableName)).findAny().get();
    }

    /**
     * 获取多租户共享类型字段名称
     *
     * @return 多租户共享类型字段名称
     */
    public String getSharedTypeColumn() {
        return properties.getSharedTypeColumn();
    }

    /**
     * 获取多租户共享租户列表字段名称
     *
     * @return 多租户共享租户列表字段名称
     */
    public String getSharedTenantIdsColumn() {
        return properties.getSharedTenantIdsColumn();
    }

    /**
     * 获取租户ID的值
     *
     * @return 租户ID的值
     */
    public Long getTenantIdLongValue() {
        return SecurityUtils.getTenantId();
    }
}