package com.zondy.mapgis.system.bootstrap;

import com.zondy.mapgis.common.security.annotation.EnableMapConfig;
import com.zondy.mapgis.common.security.annotation.EnableMapFeignClients;
import com.zondy.mapgis.common.swagger.annotation.EnableCustomSwagger3;
import com.zondy.mapgis.system.config.DataSourceConfig;
import com.zondy.mapgis.system.listener.SysUserChangedListener;
import com.zondy.mapgis.system.listener.SystemInitListener;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.ldap.LdapAutoConfiguration;
import org.springframework.context.annotation.Import;

/**
 * 系统模块
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@EnableMapConfig
@EnableCustomSwagger3
@EnableMapFeignClients
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class, LdapAutoConfiguration.class})
@Import({SystemInitListener.class, DataSourceConfig.class, SysUserChangedListener.class})
public class MapSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(MapSystemApplication.class, args);
    }
}
