package com.zondy.mapgis.listener;

import com.zondy.mapgis.system.service.ISysServiceTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

/**
 * 模块初始化监听器
 *
 * @author xiongbo
 * @since 2026/1/8 22:07
 */
@Component
public class InitListener implements ApplicationListener<ApplicationReadyEvent>, Ordered {
    @Autowired
    private ISysServiceTokenService sysServiceTokenService;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent applicationReadyEvent) {
        String context = "AnnotationConfigServletWebServerApplicationContext";

        if (applicationReadyEvent.getApplicationContext().getDisplayName().contains(context)) {
            sysServiceTokenService.loadingServiceTokenCache();
        }
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
