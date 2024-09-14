package com.zondy.mapgis.common.security.filter;

import cn.hutool.core.util.StrUtil;
import com.zondy.mapgis.common.core.utils.ip.IpUtils;
import com.zondy.mapgis.common.security.config.SecurityProperties;
import org.springframework.http.HttpStatus;
import org.springframework.util.StringUtils;

import javax.servlet.*;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 解决“主机头注入攻击”的安全问题
 * 通过参数指定返回允许的host头，默认为request url中ip一致
 * Created on 2024/7/29
 *
 * @author Chelsea
 */
public class HostHeaderFilter implements Filter {
    private List<String> hostHeaderValues = new ArrayList<>();

    public HostHeaderFilter(SecurityProperties.HostHeader hostHeader) {
        if (StringUtils.hasText(hostHeader.getAllowValues())) {
            this.hostHeaderValues = Arrays.stream(hostHeader.getAllowValues().split(",")).collect(Collectors.toList());
        }
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletResponse servletResponse = (HttpServletResponse) response;
        String serverName = IpUtils.normalize(request.getServerName());
        String localAddr = IpUtils.normalize(request.getLocalAddr());
        if (StrUtil.equals(localAddr, serverName) || hostHeaderValues.contains(serverName)) {
            chain.doFilter(request, response);
        } else {
            servletResponse.sendError(HttpStatus.FORBIDDEN.value(), "Invalid host header");
        }
    }
}
