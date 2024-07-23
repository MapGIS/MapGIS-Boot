package com.zondy.mapgis.common.mybatis.handler;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.web.domain.BaseDO;
import com.zondy.mapgis.common.security.utils.SecurityUtils;
import org.apache.ibatis.reflection.MetaObject;

import java.util.Date;

/**
 * @author xiongbo
 * @since 2024/7/22 16:45
 */
public class DefaultDBFieldHandler implements MetaObjectHandler {
    @Override
    public void insertFill(MetaObject metaObject) {
        try {
            if (ObjectUtil.isNotNull(metaObject) && metaObject.getOriginalObject() instanceof BaseDO) {
                BaseDO baseDO = (BaseDO) metaObject.getOriginalObject();
                Date current = ObjectUtil.isNotNull(baseDO.getCreateTime())
                        ? baseDO.getCreateTime() : new Date();
                baseDO.setCreateTime(current);
                baseDO.setUpdateTime(current);
                String username = StringUtils.isNotBlank(baseDO.getCreateBy())
                        ? baseDO.getCreateBy() : SecurityUtils.optUsername();
                // 当前已登录 且 创建人为空 则填充
                baseDO.setCreateBy(username);
                // 当前已登录 且 更新人为空 则填充
                baseDO.setUpdateBy(username);
            }
        } catch (Exception e) {
            throw new ServiceException("自动注入异常 => " + e.getMessage());
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        try {
            if (ObjectUtil.isNotNull(metaObject) && metaObject.getOriginalObject() instanceof BaseDO) {
                BaseDO baseDO = (BaseDO) metaObject.getOriginalObject();
                Date current = new Date();
                // 更新时间填充(不管为不为空)
                baseDO.setUpdateTime(current);
                String username = SecurityUtils.optUsername();
                // 当前已登录 更新人填充(不管为不为空)
                if (StringUtils.isNotBlank(username)) {
                    baseDO.setUpdateBy(username);
                }
            }
        } catch (Exception e) {
            throw new ServiceException("自动注入异常 => " + e.getMessage());
        }
    }
}
