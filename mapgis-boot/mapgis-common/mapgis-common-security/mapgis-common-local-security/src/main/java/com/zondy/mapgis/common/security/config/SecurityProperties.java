package com.zondy.mapgis.common.security.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;

/**
 * 安全配置
 * Created on 2024/7/29
 *
 * @author Chelsea
 */
@Data
@ConfigurationProperties("security")
public class SecurityProperties {
    @NestedConfigurationProperty
    private AllowHeader allowHeader = new AllowHeader();
    @NestedConfigurationProperty
    private HostHeader hostHeader = new HostHeader();

    /**
     * 响应头Allow自定义
     */
    @Data
    public static class AllowHeader {
        /**
         * 响应头Allow值
         */
        private String setValues = "";
    }

    /**
     * 请求头Host验证
     */
    @Data
    public static class HostHeader {
        /**
         * 是否开启Host验证
         */
        private boolean checkEnabled = false;
        /**
         * 允许的请求头Host值
         */
        private String allowValues = "";
    }
}
