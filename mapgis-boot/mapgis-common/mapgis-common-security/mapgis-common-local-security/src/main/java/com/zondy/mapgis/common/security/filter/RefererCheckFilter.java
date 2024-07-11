package com.zondy.mapgis.common.security.filter;

import cn.hutool.core.util.StrUtil;
import com.zondy.mapgis.common.core.utils.ServletUtils;
import com.zondy.mapgis.common.security.config.CsrfProperties;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 验证Referer过滤器
 * Created on 2024/7/8
 *
 * @author Chelsea
 */
public class RefererCheckFilter extends OncePerRequestFilter {
    private final List<String> allowRefererList = new ArrayList<>();

    public RefererCheckFilter(CsrfProperties.Referer referer) {
        //开发模式下本地地址
        allowRefererList.add("http://localhost:");
        allowRefererList.add("http://127.0.0.1:");
        if (StrUtil.isNotBlank(referer.getAllowUrls())) {
            allowRefererList.addAll(Arrays.stream(referer.getAllowUrls().split(",")).filter(s -> s != null && s.startsWith("http")).collect(Collectors.toList()));
        }
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String referer = request.getHeader("Referer");
        String serverAddress = ServletUtils.getServerAddress(request);
        //存在referer头，且不在白名单内，则拒绝访问
        if (StrUtil.isNotBlank(referer) && (!referer.startsWith(serverAddress) && allowRefererList.stream().noneMatch(referer::startsWith))) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Referer");
        } else {
            filterChain.doFilter(request, response);
        }
    }
}
