package com.zondy.mapgis.auth.cas.config;

import com.zondy.mapgis.auth.cas.handler.CasAuthenticationSuccessHandlerImpl;
import com.zondy.mapgis.auth.cas.service.CasUserDetailsServiceImpl;
import com.zondy.mapgis.common.core.config.ProductConfig;
import com.zondy.mapgis.common.core.config.properties.ApiPathProperties;
import com.zondy.mapgis.common.core.utils.spring.SpringUtils;
import com.zondy.mapgis.common.security.config.PermitAllUrlProperties;
import com.zondy.mapgis.common.security.filter.ApiAuthenticationTokenFilter;
import com.zondy.mapgis.common.security.filter.JwtAuthenticationTokenFilter;
import com.zondy.mapgis.common.security.handler.AuthenticationEntryPointImpl;
import com.zondy.mapgis.common.security.handler.LogoutSuccessHandlerImpl;
import com.zondy.mapgis.common.security.service.TokenService;
import com.zondy.mapgis.system.api.domain.SysCasConfig;
import com.zondy.mapgis.system.api.service.SysServiceProxy;
import org.jasig.cas.client.session.SingleSignOutFilter;
import org.jasig.cas.client.session.SingleSignOutHttpSessionListener;
import org.jasig.cas.client.validation.Cas20ServiceTicketValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.ServletListenerRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.cas.ServiceProperties;
import org.springframework.security.cas.authentication.CasAuthenticationProvider;
import org.springframework.security.cas.web.CasAuthenticationFilter;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * spring security cas默认配置
 *
 * @author xiongbo
 * @since 2022/6/9 16:18
 */
@EnableMethodSecurity(prePostEnabled = true, securedEnabled = true)
public class CasSecurityConfig {
    /**
     * 资源映射路径前缀
     */
    @Value("${file.prefix:/file}")
    public String filePrefix;

    /**
     * 自定义用户认证逻辑
     */
    @Autowired
    private UserDetailsService userDetailsService;

    /**
     * 认证失败处理类
     */
    @Autowired
    private AuthenticationEntryPointImpl unauthorizedHandler;

    /**
     * 退出处理类
     */
    @Autowired
    private LogoutSuccessHandlerImpl logoutSuccessHandler;

    /**
     * token认证过滤器
     */
    @Autowired
    private TokenService tokenService;

    /**
     * 产品配置
     */
    @Autowired
    private ProductConfig productConfig;

    /**
     * ApiPath属性
     */
    @Autowired
    private ApiPathProperties apiPathProperties;

    /**
     * 自定义用户认证逻辑
     */
    @Autowired
    private CasUserDetailsServiceImpl casUserDetailsService;

    /**
     * CAS认证成功处理类
     */
    @Autowired
    private CasAuthenticationSuccessHandlerImpl casAuthenticationSuccessHandler;

    /**
     * 系统服务代理
     */
    @Autowired
    private SysServiceProxy sysServiceProxy;

    /**
     * 允许匿名访问的地址
     */
    @Autowired
    private PermitAllUrlProperties permitAllUrl;

    /**
     * 自定义身份验证实现
     */
    @Bean
    public ProviderManager customProviderManager() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(bCryptPasswordEncoder());
        return new ProviderManager(daoAuthenticationProvider);
    }

    /**
     * anyRequest          |   匹配所有请求路径
     * access              |   SpringEl表达式结果为true时可以访问
     * anonymous           |   匿名可以访问
     * denyAll             |   用户不能访问
     * fullyAuthenticated  |   用户完全认证可以访问（非remember-me下自动登录）
     * hasAnyAuthority     |   如果有参数，参数表示权限，则其中任何一个权限可以访问
     * hasAnyRole          |   如果有参数，参数表示角色，则其中任何一个角色可以访问
     * hasAuthority        |   如果有参数，参数表示权限，则其权限可以访问
     * hasIpAddress        |   如果有参数，参数表示IP地址，如果用户IP和参数匹配，则可以访问
     * hasRole             |   如果有参数，参数表示角色，则其角色可以访问
     * permitAll           |   用户可以任意访问
     * rememberMe          |   允许通过remember-me登录的用户访问
     * authenticated       |   用户登录后可访问
     */
    @Bean
    protected SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        String strProductName = productConfig.getName();
        String strManagerPrefix = apiPathProperties.getManagerPrefix();

        return httpSecurity
                // CSRF禁用，因为不使用session
                .csrf(csrf -> csrf.disable())
                // 禁用HTTP响应标头
                .headers((headersCustomizer) -> {
                    headersCustomizer.cacheControl(cache -> cache.disable()).frameOptions(options -> options.sameOrigin());
                })
                // 认证失败处理类
                .exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler))
                // 基于token，所以不需要session
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // 过滤请求
                .authorizeHttpRequests((requests) -> {
                    // 注解标记允许匿名访问的url
                    permitAllUrl.getUrls().forEach(url -> requests.antMatchers(url).permitAll());
                    // 对于登录login 注册register 验证码captchaImage 允许匿名访问
                    requests.antMatchers(strManagerPrefix + "/auth/login",
                                    strManagerPrefix + "/auth/customLogin",
                                    strManagerPrefix + "/auth/register",
                                    strManagerPrefix + "/auth/captchaImage",
                                    strManagerPrefix + "/auth/isNeedCaptcha/**").permitAll()
                            .antMatchers(strManagerPrefix + "/auth/thirdLogin/**").permitAll()
                            .antMatchers(strManagerPrefix + "/auth/casLogin/**").permitAll()
                            // 静态资源，可匿名访问
                            .antMatchers(
                                    HttpMethod.GET,
                                    "/",
                                    "/*.html",
                                    "/**/*.html",
                                    "/**/*.css",
                                    "/**/*.js",
                                    filePrefix + "/**",
                                    "/" + strProductName + "/static/**",
                                    "/" + strProductName + "/manager/**"
                            ).permitAll()
                            .antMatchers(
                                    "/swagger-ui.html",
                                    "/swagger-resources/**",
                                    "/webjars/**",
                                    "/**/api-docs/**",
                                    "/druid/**",
                                    strManagerPrefix + "/system/webConfig/**")
                            .permitAll()
                            // 除上面外的所有请求全部需要鉴权认证
                            .antMatchers(strManagerPrefix + "/**").authenticated();
                })
                // 添加Logout filter
                .logout(logout -> logout.logoutUrl(strManagerPrefix + "/auth/logout").logoutSuccessHandler(logoutSuccessHandler))
                // 添加CAS 认证filter
                .addFilter(casAuthenticationFilter())
                // 添加JWT filter
                .addFilterBefore(new JwtAuthenticationTokenFilter(tokenService), CasAuthenticationFilter.class)
                // 添加API Token filter
                .addFilterBefore(new ApiAuthenticationTokenFilter(), JwtAuthenticationTokenFilter.class)
                .addFilterBefore(singleSignOutFilter(), CasAuthenticationFilter.class).build();
    }

    /**
     * 强散列哈希加密实现
     */
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * CAS认证过滤器
     */
    public CasAuthenticationFilter casAuthenticationFilter() throws Exception {
        CasAuthenticationFilter casAuthenticationFilter = new CasAuthenticationFilter();
        casAuthenticationFilter.setFilterProcessesUrl(apiPathProperties.getServicesPrefix() + "/auth/casLogin/login");
        AuthenticationConfiguration authenticationConfiguration = SpringUtils.getBean(AuthenticationConfiguration.class);
        casAuthenticationFilter.setAuthenticationManager(authenticationConfiguration.getAuthenticationManager());
        casAuthenticationFilter.setAuthenticationSuccessHandler(casAuthenticationSuccessHandler);
        // casAuthenticationFilter.setFilterProcessesUrl在SysConfigEvent事件响应中动态设置
        return casAuthenticationFilter;
    }

    /**
     * CAS认证Provider
     */
    @Bean
    public CasAuthenticationProvider casAuthenticationProvider() {
        CasAuthenticationProvider casAuthenticationProvider = new CasAuthenticationProvider();
        casAuthenticationProvider.setAuthenticationUserDetailsService(casUserDetailsService);
        casAuthenticationProvider.setKey("casAuthenticationProviderKey");
        casAuthenticationProvider.setTicketValidator(new Cas20ServiceTicketValidator(""));
        // casAuthenticationFilter.setServiceProperties在SysConfigEvent事件响应中动态设置
        // casAuthenticationFilter.setTicketValidator在SysConfigEvent事件响应中动态设置
        return casAuthenticationProvider;
    }

    /**
     * 单点注销过滤器
     * 用于接收cas服务端的注销请求
     */
    public SingleSignOutFilter singleSignOutFilter() {
        SingleSignOutFilter singleSignOutFilter = new SingleSignOutFilter();
        singleSignOutFilter.setIgnoreInitConfiguration(true);
        return singleSignOutFilter;
    }

    @Bean
    public ServletListenerRegistrationBean<SingleSignOutHttpSessionListener> singleSignOutHttpSessionListener() {
        ServletListenerRegistrationBean<SingleSignOutHttpSessionListener> servletListenerRegistrationBean = new ServletListenerRegistrationBean<>();
        servletListenerRegistrationBean.setListener(new SingleSignOutHttpSessionListener());
        return servletListenerRegistrationBean;
    }

    public void updateCasSecurityConfig() {
        SysCasConfig sysCasConfig = sysServiceProxy.getCasConfig();
        ServiceProperties serviceProperties = new ServiceProperties();
        CasAuthenticationProvider casAuthenticationProvider = casAuthenticationProvider();
        CasAuthenticationFilter casAuthenticationFilter = null;

        try {
            casAuthenticationFilter = casAuthenticationFilter();
        } catch (Exception e) {
            return;
        }

        // 设置cas客户端登录完整的url
        serviceProperties.setService(sysCasConfig.getCasServiceLoginUrl());
        serviceProperties.setAuthenticateAllArtifacts(true);

        casAuthenticationFilter.setFilterProcessesUrl(sysCasConfig.getCasServiceLoginPath());
        casAuthenticationProvider.setServiceProperties(serviceProperties);
        casAuthenticationProvider.setTicketValidator(new Cas20ServiceTicketValidator(sysCasConfig.getCasServerUrl()));
    }
}
