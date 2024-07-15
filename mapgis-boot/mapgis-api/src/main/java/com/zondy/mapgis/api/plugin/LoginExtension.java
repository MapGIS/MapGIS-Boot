package com.zondy.mapgis.api.plugin;

import lombok.Data;
import org.pf4j.ExtensionPoint;

import javax.servlet.http.HttpServletRequest;

/**
 * 登录扩展接口
 *
 * @author xiongbo
 * @since 2024/3/13 11:22
 */
public interface LoginExtension extends ExtensionPoint {
    @Data
    class UserInfo {
        String username;
        String password;
        boolean autoRegister = true;
    }

    /**
     * 返回用户信息
     *
     * @param request 请求
     * @return 用户信息
     */
    UserInfo getUserInfo(HttpServletRequest request);
}
