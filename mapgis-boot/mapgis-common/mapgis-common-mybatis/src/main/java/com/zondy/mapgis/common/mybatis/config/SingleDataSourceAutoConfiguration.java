package com.zondy.mapgis.common.mybatis.config;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration;
import com.zaxxer.hikari.HikariDataSource;
import com.zondy.mapgis.common.mybatis.config.properties.DataSourceProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;

/**
 * 单数据源配置,适用于不需要多数据源的场景,使用spring jdbc内置的数据源Hikari
 * 如果没有显式配置数据源bean，则根据数据库类型配置
 * Created on 2024/4/16
 *
 * @author Chelsea
 */
@EnableConfigurationProperties({DataSourceProperties.class})
@AutoConfiguration(before = {DataSourceAutoConfiguration.class, MybatisPlusAutoConfiguration.class})
public class SingleDataSourceAutoConfiguration {

    // @ConditionalOnClass(HikariDataSource.class)
    // @ConditionalOnMissingBean(DataSource.class)
    // public static class Hikari {
    //     @Bean
    //     @ConfigurationProperties(prefix = "spring.datasource.hikari")
    //     public HikariDataSource mainHikariDataSource(DataSourceProperties dataSourceProperties) {
    //         HikariDataSource dataSource = new HikariDataSource();
    //         dataSource.setPoolName("main");
    //         dataSource.setPassword(dataSourceProperties.getPassword());
    //         dataSource.setUsername(dataSourceProperties.getUsername());
    //         if ("mysql".equals(dataSourceProperties.getType())) {
    //             dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
    //             dataSource.setJdbcUrl("jdbc:mysql://" + dataSourceProperties.getHost() + ":" + dataSourceProperties.getPort() + "/" + dataSourceProperties.getName() + "?" + StrUtil.blankToDefault(dataSourceProperties.getUrlParameters(), "useUnicode=true&characterEncoding=utf8&connectTimeout=30000&socketTimeout=60000&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8"));
    //         } else {
    //             dataSource.setDriverClassName("org.postgresql.Driver");
    //             dataSource.setJdbcUrl("jdbc:postgresql://" + dataSourceProperties.getHost() + ":" + dataSourceProperties.getPort() + "/" + dataSourceProperties.getName() + "?" + StrUtil.blankToDefault(dataSourceProperties.getUrlParameters(), "useUnicode=true&characterEncoding=UTF-8&allowMultiQueries=true&serverTimezone=Asia/Shanghai"));
    //         }
    //         return dataSource;
    //     }
    // }
}
