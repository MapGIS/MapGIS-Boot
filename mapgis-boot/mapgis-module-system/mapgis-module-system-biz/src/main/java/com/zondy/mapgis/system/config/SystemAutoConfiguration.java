package com.zondy.mapgis.system.config;

import com.zondy.mapgis.system.schedule.HeartBeatScheduleTask;
import com.zondy.mapgis.system.schedule.LogEmailAlertingScheduleTask;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * 系统模块自动配置
 *
 * @author xiongbo
 * @since 2023/1/11 17:36
 */
@Configuration
@ComponentScan({"com.zondy.mapgis.system.controller", "com.zondy.mapgis.system.service.impl"})
public class SystemAutoConfiguration {
    @Configuration
    @Import({LogEmailAlertingScheduleTask.class, HeartBeatScheduleTask.class})
    public static class SystemScheduleConfiguration {
    }
}
