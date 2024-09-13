package com.zondy.mapgis.common.security.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Created on 2023/2/3.
 *
 * @author Chelsea
 */
@Configuration
@ComponentScan({"com.zondy.mapgis.common.security.config", "com.zondy.mapgis.common.security.aspect", "com.zondy.mapgis.common.security.service"})
public class CommonSecurityAutoConfiguration {
}
