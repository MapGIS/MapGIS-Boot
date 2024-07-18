package com.zondy.mapgis.system.listener;

import com.zondy.mapgis.common.cache.service.ICacheService;
import com.zondy.mapgis.common.core.constant.Constants;
import com.zondy.mapgis.system.api.event.SysUserChangedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import java.util.HashMap;

/**
 * 监听进程内的用户信息变更事件
 * 微服务模式下，需要通知其他微服务，更新用户信息
 * Created on 2024/7/9
 *
 * @author Chelsea
 */
@Component
public class SysUserChangedListener implements ApplicationListener<SysUserChangedEvent> {
    @Autowired
    private ICacheService cacheService;

    @Override
    public void onApplicationEvent(SysUserChangedEvent event) {
        HashMap<String, Object> message = new HashMap<>();
        message.put(Constants.REDIS_LISTENER_NAME, Constants.UPDATE_SYS_USER_LISTENER);
        message.put("userIds", event.getUserIdList());
        message.put("userIds", event.getUserIdList());
        cacheService.convertAndSend(Constants.REDIS_TOPIC_NAME, message);
    }
}
