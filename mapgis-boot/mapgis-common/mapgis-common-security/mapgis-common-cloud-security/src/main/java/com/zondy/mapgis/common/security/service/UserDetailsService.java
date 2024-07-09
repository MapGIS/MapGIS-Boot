package com.zondy.mapgis.common.security.service;

import com.zondy.mapgis.common.core.constant.Constants;
import com.zondy.mapgis.common.core.enums.UserStatus;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.common.core.exception.user.UserNotExistsException;
import com.zondy.mapgis.common.core.exception.user.UserPasswordNotMatchException;
import com.zondy.mapgis.common.core.utils.MessageUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.system.api.domain.SysLoginConfig;
import com.zondy.mapgis.system.api.domain.SysTenant;
import com.zondy.mapgis.system.api.domain.SysUser;
import com.zondy.mapgis.system.api.model.LoginUser;
import com.zondy.mapgis.system.api.service.SysServiceProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 用户验证处理
 *
 * @author xiongbo
 * @since 2022/11/10 9:56
 */
@Service
public class UserDetailsService {
    @Autowired
    private SysServiceProxy sysServiceProxy;

    @Autowired
    private SysPasswordService passwordService;

    @Autowired
    private SysRecordLogService recordLogService;

    /**
     * 验证登录用户
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录用户
     */
    public LoginUser loadUserByUsername(String username, String password) {
        // 获取登录配置
        final SysLoginConfig loginConfig = sysServiceProxy.getLoginConfig();

        // 查询用户信息
        LoginUser loginUser = sysServiceProxy.getUserInfo(username);

        if (StringUtils.isNull(loginUser) || StringUtils.isNull(loginUser.getUser())) {
            recordLogService.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.not.exists"));
            if (loginConfig.getFailedMessageEnabled()) {
                throw new UserNotExistsException();
            } else {
                throw new UserPasswordNotMatchException();
            }
        }
        SysUser user = loginUser.getUser();
        if (UserStatus.DELETED.getCode().equals(user.getDelFlag())) {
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
        SysTenant tenant = sysServiceProxy.getTenantInfo(user.getTenantId());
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

        passwordService.validate(user, password);

        return loginUser;
    }
}
