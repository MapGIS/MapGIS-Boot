package com.zondy.mapgis.common.security.filter;

import com.zondy.mapgis.common.core.constant.HttpStatus;
import com.zondy.mapgis.common.core.utils.ServletUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.utils.spring.SpringUtils;
import com.zondy.mapgis.common.core.web.domain.AjaxResult;
import com.zondy.mapgis.common.security.service.ApiAuthenticationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 服务令牌认证过滤器
 * 用于验证长期服务令牌的有效性，支持通过查询参数或请求头传递token
 *
 * @author xiongbo
 * @since 2026/1/7 15:53
 */
@Slf4j
@Component
public class ApiAuthenticationTokenFilter extends OncePerRequestFilter {
    private ApiAuthenticationService apiAuthenticationService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        if (apiAuthenticationService == null) {
            apiAuthenticationService = SpringUtils.getBean(ApiAuthenticationService.class);
        }

        // 获取服务令牌
        String serviceToken = apiAuthenticationService.getServiceToken(request);
        if (StringUtils.isEmpty(serviceToken)) {
            filterChain.doFilter(request, response);
            return;
        }

        // 只验证服务令牌的基本属性（存在性、过期、IP/Referer限制等）
        // 不设置认证上下文，让JWT过滤器继续处理
        boolean isValid = apiAuthenticationService.validateServiceToken(serviceToken, request);
        if (!isValid) {
            ServletUtils.renderJson(response, AjaxResult.error(HttpStatus.UNAUTHORIZED, "服务令牌验证失败"));
        }

        filterChain.doFilter(request, response);
    }
}