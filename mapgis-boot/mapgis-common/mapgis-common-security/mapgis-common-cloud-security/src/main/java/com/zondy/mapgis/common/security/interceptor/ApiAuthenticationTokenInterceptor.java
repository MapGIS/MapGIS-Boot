package com.zondy.mapgis.common.security.interceptor;

import com.zondy.mapgis.common.core.constant.HttpStatus;
import com.zondy.mapgis.common.core.utils.ServletUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.utils.spring.SpringUtils;
import com.zondy.mapgis.common.core.web.domain.AjaxResult;
import com.zondy.mapgis.common.security.service.ApiAuthenticationService;
import org.springframework.web.servlet.AsyncHandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 拦截器，用于服务令牌认证
 *
 * @author xiongbo
 * @since 2026/1/12 11:08
 */
public class ApiAuthenticationTokenInterceptor implements AsyncHandlerInterceptor {
    private ApiAuthenticationService apiAuthenticationService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        if (apiAuthenticationService == null) {
            apiAuthenticationService = SpringUtils.getBean(ApiAuthenticationService.class);
        }

        // 获取服务令牌
        String serviceToken = apiAuthenticationService.getServiceToken(request);
        if (StringUtils.isEmpty(serviceToken)) {
            return true;
        }

        // 只验证服务令牌的基本属性（存在性、过期、IP/Referer限制等）
        // 不设置认证上下文，让JWT过滤器继续处理
        boolean isValid = apiAuthenticationService.validateServiceToken(serviceToken, request);
        if (!isValid) {
            ServletUtils.renderJson(response, AjaxResult.error(HttpStatus.UNAUTHORIZED, "服务令牌验证失败"));
            return false;
        }

        return true;
    }
}
