package com.zondy.mapgis.common.security.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Csrf配置
 * Created on 2024/7/8
 *
 * @author Chelsea
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "security.csrf")
public class CsrfProperties {
    private Referer referer = new Referer();

    /**
     * referer校验参数
     */
    @Getter
    @Setter
    public static class Referer {
        /**
         * 是否开启referer校验
         */
        private boolean enabled = false;
        /**
         * 允许的referer header，多个用英文逗号分隔，默认会自动添加当前域。示例：http://ip:port
         */
        private String allowUrls;
        /**
         * 允许的url pattern，多个用英文逗号分隔，默认为/xxx/rest/manager/*
         */
        private String filterUrlPatterns;
    }
}
