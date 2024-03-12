package com.zondy.mapgis.plugins.demo2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author Chelsea
 * @date 2020/12/1
 */
@Configuration
public class SpringConfiguration {
    @Bean
    public MessageProvider messageProvider() {
        return new HelloMessageProvider();
    }
}
