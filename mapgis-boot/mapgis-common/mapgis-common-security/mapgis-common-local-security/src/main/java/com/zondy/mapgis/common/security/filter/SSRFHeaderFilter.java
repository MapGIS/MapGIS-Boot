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
public class SSRFHeaderFilter implements Filter {


    private final Integer port;
    private final String[] whiteArr;

    public SSRFHeaderFilter(Integer port, String whiteList) {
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
        String referer = request.getHeader("Referer");
        String host = request.getHeader("Host");
        if ((StrUtil.isNotBlank(referer) && referer.contains(host)) || host.contains(":" + port) || Arrays.stream(whiteArr).anyMatch(t -> t.contains(host))) {
            filterChain.doFilter(request, servletResponse);
        } else {
            ((HttpServletResponse) servletResponse).sendError(HttpServletResponse.SC_FORBIDDEN);
        }
    }

    @Override
    public void destroy() {
    }
}
