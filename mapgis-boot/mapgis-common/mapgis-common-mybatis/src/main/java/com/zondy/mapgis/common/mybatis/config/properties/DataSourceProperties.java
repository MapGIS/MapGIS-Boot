package com.zondy.mapgis.common.mybatis.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 主数据库配置
 * Created on 2024/4/8
 *
 * @author Chelsea
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "xxx.datasource")
public class DataSourceProperties {
    private String type;

    private String host;

    private Integer port;

    private String name;

    private String username;

    private String password;

    /**
     * url的参数信息，不带?
     */
    private String urlParameters;
}
