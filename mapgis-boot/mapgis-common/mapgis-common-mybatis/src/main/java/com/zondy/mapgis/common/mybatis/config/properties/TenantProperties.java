package com.zondy.mapgis.common.mybatis.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

/**
 * 租户配置信息
 *
 * @author xiongbo
 * @since 2023/10/19 11:48
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "tenant")
public class TenantProperties {
    /**
     * 多租户字段名称
     */
    private String column = "tenant_id";

    /**
     * 多租户需要过滤的数据表(包含系统表)
     */
    private List<String> ignoreTables = new ArrayList<>();

    /**
     * 多租户共享类型字段名称
     */
    private String sharedTypeColumn = "shared_type";

    /**
     * 多租户共享租户列表字段名称
     */
    private String sharedTenantIdsColumn = "shared_tenantIds";

    /**
     * 多租户需要共享的数据表
     */
    private List<SharedTable> sharedTables = new ArrayList<>();

    /**
     * 共享表
     */
    @Data
    public static class SharedTable {
        /**
         * 共享表的名称
         */
        private String name;
        /**
         * 配置系统租户该资源的默认共享范围是否为`公开`
         */
        private Boolean forSys = Boolean.FALSE;
        /**
         * 配置用户租户该资源默认的默认共享范围是否为`指定租户`，且要共享给的租户列表为`1`
         */
        private Boolean sysForAll = Boolean.FALSE;
    }
}
