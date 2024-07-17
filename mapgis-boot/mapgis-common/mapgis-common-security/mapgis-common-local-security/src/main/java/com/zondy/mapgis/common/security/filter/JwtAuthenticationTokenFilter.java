package com.zondy.mapgis.common.security.filter;

import com.zondy.mapgis.common.core.constant.HttpStatus;
import com.zondy.mapgis.common.core.constant.SecurityConstants;
import com.zondy.mapgis.common.core.utils.ServletUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.web.domain.AjaxResult;
import com.zondy.mapgis.common.security.service.TokenService;
import com.zondy.mapgis.common.security.utils.SecurityUtils;
import com.zondy.mapgis.system.api.model.LoginUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Objects;

/**
 * token过滤器 验证token有效性
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@Slf4j
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {
    private TokenService tokenService;

    public JwtAuthenticationTokenFilter(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        LoginUser loginUser = tokenService.getLoginUser(request);
        if (StringUtils.isNotNull(loginUser) && StringUtils.isNull(SecurityUtils.getAuthentication())) {
            tokenService.verifyToken(loginUser);
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginUser, null, loginUser.getAuthorities());
            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);

            String tenantkey = ServletUtils.getHeader(request, SecurityConstants.DETAILS_TENANT_KEY);
            if (StringUtils.isEmpty(tenantkey)) {
                SecurityUtils.setTenantKey(String.valueOf(loginUser.getTenantKey()));
            } else {
                SecurityUtils.setTenantKey(tenantkey);
            }

            // 校验租户ID
            String tenantId = ServletUtils.getHeader(request, SecurityConstants.DETAILS_TENANT_ID);
            if (StringUtils.isEmpty(tenantId)) {
                SecurityUtils.setTenantId(String.valueOf(loginUser.getUser().getTenantId()));
            } else if (!Objects.equals(loginUser.getUser().getTenantId(), Integer.valueOf(tenantId))) {
                // 如果传递了租户编号，则进行比对租户编号，避免越权问题
                log.error("[doFilterInternal][租户({}) User({}) 越权访问租户({}) URL({}/{})]",
                        loginUser.getUser().getTenantId(), loginUser.getUserId(), tenantId, request.getRequestURI(), request.getMethod());
                ServletUtils.renderJson(response, AjaxResult.error(HttpStatus.BAD_REQUEST, "您无权访问该租户的数据"));
                return;
            } else {
                SecurityUtils.setTenantId(tenantId);
            }
        } else {
            // 非登录用户清空租户ID
            SecurityUtils.setTenantId(null);
        }
        chain.doFilter(request, response);
    }
}
