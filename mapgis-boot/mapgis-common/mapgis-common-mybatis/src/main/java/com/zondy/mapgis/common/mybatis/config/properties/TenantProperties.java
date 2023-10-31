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
}
