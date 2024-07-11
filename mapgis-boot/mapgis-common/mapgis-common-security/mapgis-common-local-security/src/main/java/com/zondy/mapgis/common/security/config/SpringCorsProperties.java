package com.zondy.mapgis.common.security.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;

/**
 * Created on 2024/7/5
 *
 * @author Chelsea
 */
@Configuration
@ConfigurationProperties(prefix = "spring.web.cors")
public class SpringCorsProperties extends CorsConfiguration {
}

