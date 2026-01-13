package com.zondy.mapgis.gateway.filter;

import com.zondy.mapgis.common.cache.service.ICacheService;
import com.zondy.mapgis.common.core.config.properties.ApiPathProperties;
import com.zondy.mapgis.common.core.constant.CacheConstants;
import com.zondy.mapgis.common.core.constant.HttpStatus;
import com.zondy.mapgis.common.core.constant.SecurityConstants;
import com.zondy.mapgis.common.core.constant.TokenConstants;
import com.zondy.mapgis.common.core.utils.JwtUtils;
import com.zondy.mapgis.common.core.utils.ServletUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.gateway.config.properties.IgnoreWhiteProperties;
import com.zondy.mapgis.gateway.utils.WebFluxUtils;
import io.jsonwebtoken.Claims;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;

/**
 * 网关鉴权
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@Component
public class AuthFilter implements GlobalFilter, Ordered {
    private static final Logger log = LoggerFactory.getLogger(AuthFilter.class);

    /**
     * 排除过滤的 uri 地址，nacos自行添加
     */
    @Autowired
    private IgnoreWhiteProperties ignoreWhite;

    @Autowired
    private ICacheService cacheService;

    @Autowired
    private ApiPathProperties apiPathProperties;

    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    /**
     * 鉴权路径列表
     */
    @Getter(lazy = true)
    private final String[] authPaths = new String[]{apiPathProperties.getManagerPrefix() + "/**"};

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        ServerHttpRequest.Builder mutate = request.mutate();

        String url = request.getURI().getPath();
        // 跳过不需要验证的路径
        if (StringUtils.matches(url, ignoreWhite.getWhites())) {
            return chain.filter(exchange);
        }
        // 非指定(manager相关地址）校验url，跳过
        if (Arrays.stream(getAuthPaths()).noneMatch(t -> antPathMatcher.match(t, url))) {
            return chain.filter(exchange);
        }
        Map.Entry<String, String> tokenEntry = getToken(request);
        if (StringUtils.isEmpty(tokenEntry.getKey())) {
            return unauthorizedResponse(exchange, "令牌不能为空");
        }
        Claims claims = null;
        try {
            claims = JwtUtils.parseToken(tokenEntry.getKey());
        } catch (Exception e) {
            return unauthorizedResponse(exchange, "令牌已过期或验证不正确！");
        }
        if (claims == null) {
            return unauthorizedResponse(exchange, "令牌已过期或验证不正确！");
        }
        String userkey = JwtUtils.getUserKey(claims);
        if (StringUtils.equalsIgnoreCase(tokenEntry.getValue(), TokenConstants.AUTHENTICATION)) {
            boolean islogin = cacheService.hasKey(getTokenKey(userkey));
            if (!islogin) {
                return unauthorizedResponse(exchange, "登录状态已过期");
            }
        }
        String userid = JwtUtils.getUserId(claims);
        String username = JwtUtils.getUserName(claims);
        if (StringUtils.isEmpty(userid) || StringUtils.isEmpty(username)) {
            return unauthorizedResponse(exchange, "令牌验证失败");
        }

        // 设置用户信息到请求
        addHeader(mutate, SecurityConstants.USER_KEY, userkey);
        addHeader(mutate, SecurityConstants.DETAILS_USER_ID, userid);
        addHeader(mutate, SecurityConstants.DETAILS_USERNAME, username);
        // 内部请求来源参数清除
        removeHeader(mutate, SecurityConstants.FROM_SOURCE);
        return chain.filter(exchange.mutate().request(mutate.build()).build());
    }

    private void addHeader(ServerHttpRequest.Builder mutate, String name, Object value) {
        if (value == null) {
            return;
        }
        String valueStr = value.toString();
        String valueEncode = ServletUtils.urlEncode(valueStr);
        mutate.header(name, valueEncode);
    }

    private void removeHeader(ServerHttpRequest.Builder mutate, String name) {
        mutate.headers(httpHeaders -> httpHeaders.remove(name)).build();
    }

    private Mono<Void> unauthorizedResponse(ServerWebExchange exchange, String msg) {
        log.error("[鉴权异常处理]请求路径:{}", exchange.getRequest().getPath());
        return WebFluxUtils.webFluxResponseWriter(exchange.getResponse(), msg, HttpStatus.UNAUTHORIZED);
    }

    /**
     * 获取缓存key
     */
    private String getTokenKey(String token) {
        return CacheConstants.LOGIN_TOKEN_KEY + token;
    }

    /**
     * 获取请求token
     */
    private Map.Entry<String, String> getToken(ServerHttpRequest request) {
        String token = request.getHeaders().getFirst(TokenConstants.AUTHENTICATION);
        String tokenKey = TokenConstants.AUTHENTICATION;
        if (StringUtils.isEmpty(token)) {
            // 当不存在JWT时，从查询参数上获取服务令牌
            token = request.getQueryParams().getFirst(TokenConstants.TOKEN);
            tokenKey = TokenConstants.TOKEN;
            if (StringUtils.isEmpty(token)) {
                // 如果获取不到，再从请求头上继续获取
                token = request.getHeaders().getFirst(TokenConstants.TOKEN);
                tokenKey = TokenConstants.TOKEN;
            }
        }

        // 如果前端设置了令牌前缀，则裁剪掉前缀
        if (StringUtils.isNotEmpty(token) && token.startsWith(TokenConstants.PREFIX)) {
            token = token.replaceFirst(TokenConstants.PREFIX, StringUtils.EMPTY);
        }
        return new AbstractMap.SimpleEntry<>(token, tokenKey);
    }

    @Override
    public int getOrder() {
        return -200;
    }
}
