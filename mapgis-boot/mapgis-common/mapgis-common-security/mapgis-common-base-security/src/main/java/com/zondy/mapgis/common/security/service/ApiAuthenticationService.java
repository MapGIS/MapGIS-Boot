package com.zondy.mapgis.common.security.service;

import com.zondy.mapgis.common.cache.service.ICacheService;
import com.zondy.mapgis.common.core.constant.CacheConstants;
import com.zondy.mapgis.common.core.constant.TokenConstants;
import com.zondy.mapgis.common.core.utils.JsonUtils;
import com.zondy.mapgis.common.core.utils.JwtUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.utils.crypto.HashUtils;
import com.zondy.mapgis.common.core.utils.ip.IpUtils;
import com.zondy.mapgis.system.api.domain.SysServiceTokenConfig;
import com.zondy.mapgis.system.api.model.LoginUser;
import com.zondy.mapgis.system.api.service.SysServiceProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

/**
 * 服务令牌认证服务接口
 *
 * @author xiongbo
 * @since 2026/1/12 11:19
 */
@Component
public class ApiAuthenticationService {
    @Autowired
    private ICacheService cacheService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private SysServiceProxy sysServiceProxy;

    public String getServiceToken(HttpServletRequest request) {
        // 优先从查询参数获取
        String token = request.getParameter(TokenConstants.TOKEN);
        if (StringUtils.isNotEmpty(token)) {
            return token;
        }

        // 从请求头获取
        token = request.getHeader(TokenConstants.TOKEN);
        if (StringUtils.isNotEmpty(token)) {
            return token;
        }

        return "";
    }

    /**
     * 验证服务令牌有效性
     *
     * @param serviceToken 服务令牌
     * @param request      请求对象
     * @return true: 令牌有效, false: 令牌无效
     */
    public boolean validateServiceToken(String serviceToken, HttpServletRequest request) {
        // 从缓存获取服务令牌信息
        String cacheKey = CacheConstants.SYS_SERVICE_TOKEN_KEY + HashUtils.sha256Hex(serviceToken);
        String tokenJson = cacheService.getCacheObject(cacheKey);

        if (StringUtils.isEmpty(tokenJson)) {
            return false;
        }

        SysServiceTokenConfig serviceTokenConfig;

        try {
            serviceTokenConfig = JsonUtils.parseObject(tokenJson, SysServiceTokenConfig.class);
        } catch (Exception e) {
            return false;
        }

        // 检查令牌是否被禁用
        if (serviceTokenConfig.getDisabled() != null && serviceTokenConfig.getDisabled() == 1L) {
            return false;
        }

        // 检查令牌是否过期
        if (serviceTokenConfig.getExpireTime() != null && serviceTokenConfig.getExpireTime().before(new Date())) {
            return false;
        }

        // 检查访问限制
        if (!checkAccessLimit(serviceTokenConfig, request)) {
            return false;
        }

        LoginUser loginUser = tokenService.getLoginUser(request);
        if (StringUtils.isNull(loginUser)) {
            loginUser = sysServiceProxy.getUserInfo(serviceTokenConfig.getUserName());

            if (StringUtils.isNotNull(loginUser)) {
                loginUser.setServiceTokenAuth(true);
                loginUser.setToken(JwtUtils.getUserKey(serviceToken));
                tokenService.setUserAgent(loginUser);
                tokenService.refreshToken(loginUser);
            }
        }

        return loginUser != null;
    }

    /**
     * 检查访问限制
     */
    private boolean checkAccessLimit(SysServiceTokenConfig serviceTokenConfig, HttpServletRequest request) {
        Long limitType = serviceTokenConfig.getLimitType();
        String limitInfo = serviceTokenConfig.getLimitInfo();

        if (limitType == 1L) {
            // 1: 仅令牌验证，无其他限制
            return true;
        }

        if (limitType == 2L) {
            // 2: 令牌+IP限制
            String clientIp = IpUtils.getIpAddr(request);
            return StringUtils.isNotEmpty(limitInfo) && limitInfo.contains(clientIp);
        }

        if (limitType == 3L) {
            // 3: 令牌+Referer限制
            String referer = request.getHeader("Referer");
            return StringUtils.isNotEmpty(referer) && StringUtils.isNotEmpty(limitInfo) &&
                    limitInfo.contains(referer);
        }

        return false;
    }
}
