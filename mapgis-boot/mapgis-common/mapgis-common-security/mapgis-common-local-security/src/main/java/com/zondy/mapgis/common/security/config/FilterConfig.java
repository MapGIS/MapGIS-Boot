package com.zondy.mapgis.common.security.config;

import cn.hutool.core.util.StrUtil;
import com.zondy.mapgis.common.core.config.properties.ApiPathProperties;
import com.zondy.mapgis.common.repeatsubmit.filter.RepeatableFilter;
import com.zondy.mapgis.common.security.filter.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.util.StringUtils;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Filter配置
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@Configuration
public class FilterConfig {
    @Value("${security.xss.excludes}")
    private String excludes;

    @Value("${security.xss.urlPatterns}")
    private String urlPatterns;

    @Value("${security.ssrf.whitelist}")
    private String whiteList;

    @Value("${server.port}")
    public Integer port;

    @SuppressWarnings({"rawtypes", "unchecked"})
    @Bean
    @ConditionalOnProperty(value = "security.xss.enabled", havingValue = "true")
    public FilterRegistrationBean xssFilterRegistration() {
        FilterRegistrationBean registration = new FilterRegistrationBean();
        registration.setDispatcherTypes(DispatcherType.REQUEST);
        registration.setFilter(new XssFilter());
        registration.addUrlPatterns(StringUtils.split(urlPatterns, ","));
        registration.setName("xssFilter");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE);
        Map<String, String> initParameters = new HashMap<String, String>();
        initParameters.put("excludes", excludes);
        registration.setInitParameters(initParameters);
        return registration;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    @Bean
    public FilterRegistrationBean someFilterRegistration() {
        FilterRegistrationBean registration = new FilterRegistrationBean();
        registration.setFilter(new RepeatableFilter());
        registration.addUrlPatterns("/*");
        registration.setName("repeatableFilter");
        registration.setOrder(Ordered.LOWEST_PRECEDENCE);
        return registration;
    }

    @ConditionalOnProperty(value = "security.ssrf.enabled", havingValue = "true", matchIfMissing = true)
    @Bean
    public FilterRegistrationBean<Filter> ssrfHeaderFilterRegistration() {
        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new SsrfHeaderFilter(port, whiteList));
        registration.addUrlPatterns("/*");
        registration.setName("SSRFHeaderFilter");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return registration;
    }

    @Bean
    public FilterRegistrationBean<Filter> allowHeaderSecurityFilter(SecurityProperties securityProperties) {
        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new AllowHeaderFilter(securityProperties.getAllowHeader()));
        registration.setName("allowHeaderSecurityFilter");
        return registration;
    }

    @ConditionalOnProperty(value = "security.hostHeader.checkEnabled", havingValue = "true")
    @Bean
    public FilterRegistrationBean<Filter> hostHeaderSecurityFilter(SecurityProperties securityProperties) {
        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new HostHeaderFilter(securityProperties.getHostHeader()));
        registration.setName("hostHeaderSecurityFilter");
        return registration;
    }

    /**
     * 跨域配置，需要控制filter的次序，保证在jwt、token认证之前
     */
    @Bean
    public FilterRegistrationBean<Filter> corsFilter(SpringCorsProperties corsProperties) {
        CorsConfiguration config = new CorsConfiguration(corsProperties);
        // 设置访问源请求方法,默认只有GET/POST/HEAD
        if (config.getAllowedMethods() == null) {
            config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "HEAD", "PATCH"));
        }
        config.applyPermitDefaultValues();
        // 添加映射路径，拦截一切请求
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new CorsFilter(source));
        registration.setOrder(-1000);
        registration.setName("CorsFilter");
        // 返回新的CorsFilter
        return registration;
    }

    /**
     * referer头验证的过滤器，解决csrf漏洞
     */
    @Bean
    @ConditionalOnProperty(value = "security.csrf.referer.enabled", havingValue = "true")
    public FilterRegistrationBean<Filter> refererCheckFilterRegistration(CsrfProperties csrfProperties,
                                                                         ApiPathProperties apiPathProperties) {
        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>();
        registration.setDispatcherTypes(DispatcherType.REQUEST);
        registration.setFilter(new RefererCheckFilter(csrfProperties.getReferer()));
        String[] urls;
        if (StringUtils.hasText(csrfProperties.getReferer().getFilterUrlPatterns())) {
            urls = StrUtil.splitToArray(csrfProperties.getReferer().getFilterUrlPatterns(), ",");
        } else {
            urls = new String[]{apiPathProperties.getManagerPrefix() + "/*"};
        }
        registration.addUrlPatterns(urls);
        registration.setName("refererCheckFilter");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return registration;
    }
}
