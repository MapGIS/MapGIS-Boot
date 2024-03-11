package com.zondy.mapgis.auth.cas.service;

import com.zondy.mapgis.auth.api.service.SysLoginService;
import com.zondy.mapgis.auth.cas.model.CasLoginUser;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.system.api.domain.SysAuthExtraConfig;
import com.zondy.mapgis.system.api.model.LoginUser;
import com.zondy.mapgis.system.api.service.SysServiceProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.cas.authentication.CasAssertionAuthenticationToken;
import org.springframework.security.core.userdetails.AuthenticationUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * 用于加载用户信息,实现AuthenticationUserDetailsService接口
 *
 * @author xiongbo
 * @since 2022/6/7 8:44
 */
@Service
public class CasUserDetailsServiceImpl implements AuthenticationUserDetailsService<CasAssertionAuthenticationToken> {

    @Autowired
    private SysLoginService loginService;

    @Autowired
    private SysServiceProxy sysServiceProxy;

    @Override
    public UserDetails loadUserDetails(CasAssertionAuthenticationToken token) throws UsernameNotFoundException {
        LoginUser loginUser = null;
        String username = token.getName();

        // 通过cas登录的用户在系统中可能不存在
        try {
            loginUser = loginService.loadUserByUsername(username);
        } catch (Exception ignored) {
        }
        // 如果该用户不存在，新建一个第三方用户
        if (loginUser == null) {
            // 获取初始密码
            String password = sysServiceProxy.getInitPasswordConfig();
            // 注册账号
            SysAuthExtraConfig oauthConfig = sysServiceProxy.getOAuthConfig();
            Long[] userGroupIds = oauthConfig.getDefaultUserGroupIds();
            loginService.register(username, password, userGroupIds, null);
            // 重新登录
            loginUser = loginService.loadUserByUsername(username);
        }
        try {
            loginService.afterSuccessLogin(loginUser, username);
            CasLoginUser casLoginUser = new CasLoginUser();
            casLoginUser.setLoginUser(loginUser);
            return casLoginUser;
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
    }
}