package com.zondy.mapgis.common.plugin.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Created on 2023/2/3.
 *
 * @author Chelsea
 */
@Configuration
@ComponentScan({"com.zondy.mapgis.common.plugin.config", "com.zondy.mapgis.common.plugin.loader", "com.zondy.mapgis.common.plugin.manager"})
public class CommonPluginAutoConfiguration {
}
