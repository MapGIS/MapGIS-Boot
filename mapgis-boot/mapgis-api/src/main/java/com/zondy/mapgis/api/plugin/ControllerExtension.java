package com.zondy.mapgis.api.plugin;

import org.pf4j.ExtensionPoint;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Created on 2022/4/21.
 *
 * @author Chelsea
 */
public interface ControllerExtension extends ExtensionPoint {
    /**
     * 当前REST扩展服务的自述信息、
     * 用于在IGServer服务管理中调用服务基地址时，返回的服务信息
     * 开发者可根据实际需要，实现该方法，将扩展服务的详细自述信息通过该接口提供给使用者
     *
     * @return 返回text的信息
     */
    @GetMapping("")
    default ResponseEntity<?> getServiceInfo() {
        return ResponseEntity.ok("这是一个基于SpringMVC的REST扩展服务：" + this.getClass().getName());
    }
}
