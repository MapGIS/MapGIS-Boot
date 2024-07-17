package com.zondy.mapgis.common.core.event;

import lombok.Getter;

import java.util.EventObject;

/**
 * spring配置变更事件
 * Created on 2024/4/23
 *
 * @author Chelsea
 */
public class ConfigChangedEvent extends EventObject {
    @Getter
    private Object config;

    public ConfigChangedEvent(Object config, Object source) {
        super(source);
        this.config = config;
    }
}
