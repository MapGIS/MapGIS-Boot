package com.zondy.mapgis.common.security.filter;

import cn.hutool.core.util.StrUtil;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;

/**
 * @author Chelsea
 * @since 2023/2/17 10:59
 */
public class SsrfHeaderFilter implements Filter {
    private final Integer port;
    private final String[] whiteArr;

    public SsrfHeaderFilter(Integer port, String whiteList) {
        this.port = port;
        String[] whiteArr = new String[0];
        if (StrUtil.isNotBlank(whiteList)) {
            whiteArr = whiteList.split(",");
        }
        this.whiteArr = whiteArr;
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        if (isValidRequest(request)) {
            filterChain.doFilter(request, servletResponse);
        } else {
            ((HttpServletResponse) servletResponse).sendError(HttpServletResponse.SC_FORBIDDEN);
        }
    }

    @Override
    public void destroy() {
    }

    private boolean isValidRequest(HttpServletRequest request) {
        String referer = request.getHeader("Referer");
        String host = request.getHeader("Host");
        // 空 referer 被认为是有效的
        if (StrUtil.isBlank(referer)) {
            return true;
        }
        // host 包含应用端口，被认为是有效的
        if (host.contains(":" + port)) {
            return true;
        }
        // 如果 referer 包含 host，也认为是有效的
        if (StrUtil.isNotBlank(referer) && referer.contains(host)) {
            return true;
        }
        // 判断白名单中是否包含
        return Arrays.stream(whiteArr).anyMatch(t -> t.contains(host));
    }
}
