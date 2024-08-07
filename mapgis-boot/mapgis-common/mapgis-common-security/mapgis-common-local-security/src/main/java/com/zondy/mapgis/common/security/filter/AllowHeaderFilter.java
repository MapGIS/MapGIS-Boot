package com.zondy.mapgis.common.security.filter;

import com.zondy.mapgis.common.security.config.SecurityProperties;
import org.springframework.util.StringUtils;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 解决options请求返回allow头支持所有method的安全问题
 * 通过参数指定返回Allow的返回头内容
 * Created on 2024/7/29
 *
 * @author Chelsea
 */
public class AllowHeaderFilter implements Filter {
    private String allowHeaderValue = "GET,HEAD,OPTIONS";

    public AllowHeaderFilter(SecurityProperties.AllowHeader allowHeader) {
        if (StringUtils.hasText(allowHeader.getSetValues())) {
            this.allowHeaderValue = allowHeader.getSetValues();
        }
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest servletRequest = (HttpServletRequest) request;
        HttpServletResponse servletResponse = (HttpServletResponse) response;
        if ("OPTIONS".equalsIgnoreCase(servletRequest.getMethod())) {
            servletResponse.setHeader("Allow", allowHeaderValue);
        }
        chain.doFilter(request, response);
    }
}
