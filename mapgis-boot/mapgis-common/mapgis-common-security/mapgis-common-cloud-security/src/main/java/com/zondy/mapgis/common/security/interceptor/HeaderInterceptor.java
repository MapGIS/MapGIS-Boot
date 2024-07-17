package com.zondy.mapgis.common.security.interceptor;

import com.zondy.mapgis.common.core.constant.HttpStatus;
import com.zondy.mapgis.common.core.constant.SecurityConstants;
import com.zondy.mapgis.common.core.context.SecurityContextHolder;
import com.zondy.mapgis.common.core.utils.ServletUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.web.domain.AjaxResult;
import com.zondy.mapgis.common.security.auth.AuthUtil;
import com.zondy.mapgis.common.security.utils.SecurityUtils;
import com.zondy.mapgis.system.api.model.LoginUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.AsyncHandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Objects;

/**
 * 自定义请求头拦截器，将Header数据封装到线程变量中方便获取
 * 注意：此拦截器会同时验证当前用户有效期自动刷新有效期
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@Slf4j
public class HeaderInterceptor implements AsyncHandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        SecurityContextHolder.setUserId(ServletUtils.getHeader(request, SecurityConstants.DETAILS_USER_ID));
        SecurityContextHolder.setUserName(ServletUtils.getHeader(request, SecurityConstants.DETAILS_USERNAME));
        SecurityContextHolder.setUserKey(ServletUtils.getHeader(request, SecurityConstants.USER_KEY));

        String token = SecurityUtils.getToken();
        if (StringUtils.isNotEmpty(token)) {
            LoginUser loginUser = AuthUtil.getLoginUser(token);
            if (StringUtils.isNotNull(loginUser)) {
                AuthUtil.verifyLoginUserExpire(loginUser);
                SecurityContextHolder.set(SecurityConstants.LOGIN_USER, loginUser);

                String tenantKey = ServletUtils.getHeader(request, SecurityConstants.DETAILS_TENANT_KEY);
                if (StringUtils.isEmpty(tenantKey)) {
                    SecurityUtils.setTenantKey(String.valueOf(loginUser.getTenantKey()));
                } else {
                    SecurityUtils.setTenantKey(tenantKey);
                }

                // 校验租户ID
                String tenantId = ServletUtils.getHeader(request, SecurityConstants.DETAILS_TENANT_ID);
                if (StringUtils.isEmpty(tenantId)) {
                    SecurityUtils.setTenantId(String.valueOf(loginUser.getUser().getTenantId()));
                } else if (!Objects.equals(loginUser.getUser().getTenantId(), Integer.valueOf(tenantId))) {
                    // 如果传递了租户编号，则进行比对租户编号，避免越权问题
                    log.error("[preHandle][租户({}) User({}) 越权访问租户({}) URL({}/{})]",
                            loginUser.getUser().getTenantId(), loginUser.getUserId(), tenantId, request.getRequestURI(), request.getMethod());
                    ServletUtils.renderJson(response, AjaxResult.error(HttpStatus.BAD_REQUEST, "您无权访问该租户的数据"));
                    return false;
                } else {
                    SecurityUtils.setTenantId(tenantId);
                }
            }
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
            throws Exception {
        SecurityContextHolder.remove();
    }
}
