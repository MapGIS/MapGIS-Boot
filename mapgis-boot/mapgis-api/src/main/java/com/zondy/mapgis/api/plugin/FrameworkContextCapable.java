package com.zondy.mapgis.api.plugin;

import org.springframework.context.ApplicationContext;

/**
 * 获取框架的容器接口
 * Created on 2022/4/21.
 *
 * @author Chelsea
 */
public interface FrameworkContextCapable {
    /**
     * @param applicationContext 获取框架的bean容器，用于获取框架中bean对象
     */
    void setFrameworkApplicationContext(ApplicationContext applicationContext);
}
