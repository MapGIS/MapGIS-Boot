package com.zondy.mapgis.system.api.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * 用户信息变更事件，包括更新、删除，用户信息变更后，通知其他进程更新用户缓存
 * 注意用户删除为逻辑删除，在缓存中标记为删除
 * 在igs服务中，需要对userId关联的用户roles列表做缓存，用于token认证
 * Created on 2024/7/9
 *
 * @author Chelsea
 */
@Getter
public class SysUserChangedEvent extends ApplicationEvent {
    private final Set<Long> userIdList = new HashSet<>();
    private final boolean isDelete;

    public SysUserChangedEvent(Object source, long userId) {
        this(source, userId, false);
    }

    public SysUserChangedEvent(Object source, Long[] userId) {
        this(source, userId, false);
    }

    public SysUserChangedEvent(Object source, long userId, boolean isDelete) {
        super(source);
        this.userIdList.add(userId);
        this.isDelete = isDelete;
    }

    public SysUserChangedEvent(Object source, Long[] userIds, boolean isDelete) {
        super(source);
        Collections.addAll(this.userIdList, userIds);
        this.isDelete = isDelete;
    }
}
