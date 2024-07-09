package com.zondy.mapgis.common.security.service;

import com.zondy.mapgis.common.core.constant.Constants;
import com.zondy.mapgis.common.core.enums.UserStatus;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.common.core.exception.user.UserNotExistsException;
import com.zondy.mapgis.common.core.exception.user.UserPasswordNotMatchException;
import com.zondy.mapgis.common.core.utils.MessageUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.security.context.AuthenticationContextHolder;
import com.zondy.mapgis.system.api.domain.SysLoginConfig;
import com.zondy.mapgis.system.api.domain.SysTenant;
import com.zondy.mapgis.system.api.domain.SysUser;
import com.zondy.mapgis.system.api.model.LoginUser;
import com.zondy.mapgis.system.api.service.ISysPermissionService;
import com.zondy.mapgis.system.api.service.ISysTenantService;
import com.zondy.mapgis.system.api.service.ISysUserService;
import com.zondy.mapgis.system.api.service.SysServiceProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 用户验证处理
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private ISysUserService userService;

    @Autowired
    private SysPasswordService passwordService;

    @Autowired
    private SysRecordLogService recordLogService;

    @Autowired
    private ISysPermissionService permissionService;

    @Autowired
    private ISysTenantService tenantService;

    @Autowired
    private SysServiceProxy sysServiceProxy;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 获取登录配置
        final SysLoginConfig loginConfig = sysServiceProxy.getLoginConfig();

        // 查询用户信息
        SysUser user = userService.selectUserByUserName(username);
        if (StringUtils.isNull(user)) {
            recordLogService.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.not.exists"));
            if (loginConfig.getFailedMessageEnabled()) {
                throw new UserNotExistsException();
            } else {
                throw new UserPasswordNotMatchException();
            }
        } else if (UserStatus.DELETED.getCode().equals(user.getDelFlag())) {
            recordLogService.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.delete"));
            if (loginConfig.getFailedMessageEnabled()) {
                throw new ServiceException("对不起，您的账号：" + username + " 已被删除");
            } else {
                throw new UserPasswordNotMatchException();
            }
        } else if (UserStatus.DISABLE.getCode().equals(user.getStatus())) {
            recordLogService.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.blocked"));
            if (loginConfig.getFailedMessageEnabled()) {
                throw new ServiceException("对不起，您的账号：" + username + " 已停用");
            } else {
                throw new UserPasswordNotMatchException();
            }
        }

        // 查询租户信息
        SysTenant tenant = tenantService.selectSysTenantByTenantId(user.getTenantId());
        if (StringUtils.isNull(tenant)) {
            recordLogService.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.tenant.not.exists"));
            throw new ServiceException("登录用户：" + username + " 所属的租户：" + tenant.getTenantName() + " 不存在");
        } else if (UserStatus.DELETED.getCode().equals(tenant.getDelFlag())) {
            recordLogService.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.tenant.delete"));
            throw new ServiceException("对不起，您的账号：" + username + " 所属的租户：" + tenant.getTenantName() + " 已被删除");
        } else if (UserStatus.DISABLE.getCode().equals(tenant.getStatus())) {
            recordLogService.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.tenant.blocked"));
            throw new ServiceException("对不起，您的账号：" + username + " 所属的租户：" + tenant.getTenantName() + " 已停用");
        } else if (tenant.getTenantTime() != null && tenant.getTenantTime().compareTo(new Date()) < 0) {
            recordLogService.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.tenant.expire"));
            throw new ServiceException("对不起，您的账号：" + username + " 所属的租户：" + tenant.getTenantName() + " 已过期");
        }

        Authentication usernamePasswordAuthenticationToken = AuthenticationContextHolder.getContext();

        if (usernamePasswordAuthenticationToken != null) {
            String password = usernamePasswordAuthenticationToken.getCredentials().toString();

            passwordService.validate(user, password);
        }

        return createLoginUser(user);
    }

    public UserDetails createLoginUser(SysUser user) {
        return new LoginUser(user.getUserId(), user.getDeptId(), user, permissionService.getMenuPermission(user));
    }
}
