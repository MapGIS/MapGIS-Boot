package com.zondy.mapgis.auth.api.service;

import com.zondy.mapgis.auth.api.domain.model.LoginBody;
import com.zondy.mapgis.auth.api.domain.model.RegisterBody;
import com.zondy.mapgis.common.cache.service.ICacheService;
import com.zondy.mapgis.common.captcha.service.IValidateCodeService;
import com.zondy.mapgis.common.core.constant.UserConstants;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.common.core.utils.CacheUtils;
import com.zondy.mapgis.common.core.utils.DateUtils;
import com.zondy.mapgis.common.core.utils.MessageUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.utils.ip.IpUtils;
import com.zondy.mapgis.common.core.utils.spring.SpringUtils;
import com.zondy.mapgis.common.ldap.utils.LdapUtils;
import com.zondy.mapgis.system.api.domain.SysLdapConfig;
import com.zondy.mapgis.system.api.domain.SysLoginConfig;
import com.zondy.mapgis.system.api.domain.SysRegisterConfig;
import com.zondy.mapgis.system.api.domain.SysUser;
import com.zondy.mapgis.system.api.model.LoginUser;
import com.zondy.mapgis.system.api.service.SysServiceProxy;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;

/**
 * 基础登录服务
 *
 * @author xiongbo
 * @since 2022/11/10 17:29
 */
public abstract class BaseLoginService {
    @Autowired
    private SysServiceProxy sysServiceProxy;

    @Autowired
    private IValidateCodeService validateCodeService;

    /**
     * 登录验证
     *
     * @param loginBody 登录对象
     * @return 返回Token
     */
    public String login(LoginBody loginBody) {
        // 登录之前操作
        beforeLogin(loginBody);

        // 用户名和密码
        String username = loginBody.getUsername(), password = loginBody.getPassword();

        // 如果启用了LDAP登录
        SysLdapConfig ldapConfig = sysServiceProxy.getLdapConfig();

        if (ldapConfig.getEnabled()) {
            if (LdapUtils.authenticate(new LdapUtils.LdapConfig(ldapConfig.getUrl(), ldapConfig.getBase(), ldapConfig.getUserDn(), ldapConfig.getPassword()), username, password)) {
                // 登录成功，查看用户在原有列表中是否存在，存在则直接无密码登录，如果不存在，则需要创建
                // 登录失败，再继续原来的用户验证逻辑
                checkUserExistOrCreate(username, ldapConfig);
                return login(username);
            }
        }

        // 用户登录验证
        LoginUser loginUser = authenticateLogin(username, password);
        finallyDisposeOnAuthenticateLogin();

        // 成功登录之后操作
        afterSuccessLogin(loginUser, username);
        // 生成token
        return createToken(loginUser);
    }

    /**
     * 无密码登录验证，用户第三方用户系统对接，需要根据有效的用户返回Token
     */
    public String login(String username) {
        // 无密码加载用户
        LoginUser loginUser = null;
        try {
            loginUser = loadUserByUsername(username);
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        // 成功登录之后操作
        afterSuccessLogin(loginUser, username);
        // 生成token
        return createToken(loginUser);
    }

    /**
     * 登录之前操作
     *
     * @param loginBody 登录对象
     */
    public void beforeLogin(LoginBody loginBody) {
        // 校验验证码
        if (isNeedCaptcha(loginBody.getUsername())) {
            validateCodeService.checkCaptcha(loginBody.getCode(), loginBody.getUuid());
        }
    }

    /**
     * 验证用户名密码
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录用户
     */
    public abstract LoginUser authenticateLogin(String username, String password);

    /**
     * 验证用户名密码时最终异常处置
     */
    public void finallyDisposeOnAuthenticateLogin() {
    }

    /**
     * 加载用户
     *
     * @param username 用户名
     * @return 登录用户
     */
    public abstract LoginUser loadUserByUsername(String username);

    /**
     * 成功登录之后操作
     *
     * @param loginUser 登录用户
     * @param username  用户名
     */
    public abstract void afterSuccessLogin(LoginUser loginUser, String username);

    /**
     * 创建Token
     *
     * @param loginUser 登录用户
     * @return Token
     */
    public abstract String createToken(LoginUser loginUser);

    /**
     * 注册用户
     *
     * @param registerBody 注册对象
     */
    public void register(RegisterBody registerBody) {
        // 注册之前操作
        beforeRegister(registerBody);

        // 用户名和密码
        String username = registerBody.getUsername();
        SysRegisterConfig sysRegisterConfig = sysServiceProxy.getRegisterConfig();

        // 检测是否开启注册功能
        if (!sysRegisterConfig.getEnabled()) {
            throw new ServiceException(MessageUtils.message("user.register.disabled"));
        }

        // 注册
        registerTestCheck(sysRegisterConfig, registerBody);

        // 注册之后操作
        afterSuccessRegister(username);
    }

    /**
     * 注册之前操作
     *
     * @param registerBody 注册对象
     */
    public void beforeRegister(RegisterBody registerBody) {
        boolean captchaEnabled = sysServiceProxy.getLoginConfig().getCaptchaEnabled();

        // 校验验证码
        if (captchaEnabled) {
            validateCodeService.checkCaptcha(registerBody.getCode(), registerBody.getUuid());
        }
    }

    /**
     * 带有部门和邮箱的注册
     */
    public void registerTestCheck(SysRegisterConfig sysRegisterConfig, RegisterBody registerBody) {
        register(registerBody.getUsername(), registerBody.getPassword(), null, sysRegisterConfig.getDefaultRoleIds(),
                registerBody.getNickname(), registerBody.getDeptId(), registerBody.getEmail(), !sysRegisterConfig.getEnabledCheck());
    }

    /**
     * 注册
     */
    public void register(String username, String password, Long[] userGroupsIds, Long[] roleIds) {
        register(username, password, userGroupsIds, roleIds, null, null, null, true);
    }

    /**
     * 注册
     */
    public void register(String username, String password, Long[] userGroupsIds, Long[] roleIds, String nickname, Long deptId, String email,
                         Boolean exemptCheck) {
        // 用户名或密码为空 错误
        if (StringUtils.isAnyBlank(username, password)) {
            throw new ServiceException(MessageUtils.message("user.not.null"));
        }
        if (username.length() < UserConstants.USERNAME_MIN_LENGTH
                || username.length() > UserConstants.USERNAME_MAX_LENGTH) {
            throw new ServiceException(MessageUtils.message("user.username.not.valid"));
        }
        if (password.length() < UserConstants.PASSWORD_MIN_LENGTH
                || password.length() > UserConstants.PASSWORD_MAX_LENGTH) {
            throw new ServiceException(MessageUtils.message("user.password.not.valid"));
        }

        // 注册用户信息
        SysUser sysUser = new SysUser();
        sysUser.setUserName(username);
        sysUser.setNickName(StringUtils.isNotBlank(nickname) ? nickname : username);
        sysUser.setPassword(getEncryptPassword(password));
        if (!StringUtils.isEmpty(userGroupsIds)) {
            sysUser.setUserGroupIds(userGroupsIds);
        }

        if (!StringUtils.isEmpty(roleIds)) {
            sysUser.setRoleIds(roleIds);
        }

        if (StringUtils.isNotNull(deptId)) {
            sysUser.setDeptId(deptId);
        }

        if (StringUtils.isNotBlank(email)) {
            sysUser.setEmail(email);
        }

        sysServiceProxy.registerUserInfo(sysUser, exemptCheck);
    }

    /**
     * 获取加密后的密码
     *
     * @param password 原始密码
     * @return 加密后的密码
     */
    public abstract String getEncryptPassword(String password);

    /**
     * 成功注册之后操作
     *
     * @param username 用户名
     */
    public abstract void afterSuccessRegister(String username);

    /**
     * 记录登录信息
     *
     * @param userId 用户ID
     * @param ip     登录IP
     */
    public void recordLoginInfo(Long userId, String ip, Long tenantId) {
        SysUser sysUser = new SysUser();
        sysUser.setUserId(userId);
        sysUser.setLoginIp(ip);
        sysUser.setLoginDate(DateUtils.getNowDate());
        sysUser.setTenantId(tenantId);
        sysServiceProxy.updateUserProfile(sysUser);
    }

    /**
     * 查看用户是否存在，不存在就创建用户
     */
    public void checkUserExistOrCreate(String username, SysLdapConfig ldapConfig) {
        // 查询用户信息
        LoginUser loginUser = sysServiceProxy.getUserInfo(username);

        if (StringUtils.isNull(loginUser) || StringUtils.isNull(loginUser.getUser())) {
            // 不存在用户
            Long[] userGroupIds = ldapConfig.getDefaultUserGroupIds();
            String password = sysServiceProxy.getInitPasswordConfig();
            List<String> userGroups = LdapUtils.getUserGroups(new LdapUtils.LdapConfig(ldapConfig.getUrl(), ldapConfig.getBase(), ldapConfig.getUserDn(), ldapConfig.getPassword()), username);
            List<SysLdapConfig.SysLdapRoleMappingItem> roleMapping = ldapConfig.getRoleMapping();
            List<Long> allRoleIds = new ArrayList<>();

            // 根据群组查找是否有给该群组映射角色，如果有，则拿到所有的roleId
            for (String userGroup : userGroups) {
                for (SysLdapConfig.SysLdapRoleMappingItem mappingItem : roleMapping) {
                    if (mappingItem.getExternalRole().equals(userGroup)) {
                        allRoleIds.addAll(Arrays.asList(mappingItem.getSystemRoleIds()));
                    }
                }
            }

            // 去重
            LinkedHashSet<Long> allRoleIdSet = new LinkedHashSet<>(allRoleIds);

            Long[] roleIds = new Long[allRoleIdSet.size()];
            Iterator iter = allRoleIdSet.iterator();
            for (int i = 0; iter.hasNext(); i++) {
                roleIds[i] = (Long) iter.next();
            }

            // 注册账号
            register(username, password, userGroupIds, roleIds);
        }
    }

    /**
     * 是否需要验证码
     *
     * @param username
     */
    public boolean isNeedCaptcha(String username) {
        String ip = IpUtils.getIpAddr();
        SysLoginConfig sysLoginConfig = sysServiceProxy.getLoginConfig();
        Boolean captchaEnabled = sysLoginConfig.getCaptchaEnabled();
        final Integer maxRetryCount = sysLoginConfig.getMaxRetryCount();

        if (!captchaEnabled) {
            return false;
        }

        Integer retryCount = SpringUtils.getBean(ICacheService.class).getCacheObject(CacheUtils.getCaptchaLoginCacheKey(username, ip));

        if (retryCount == null) {
            retryCount = 0;
        }

        return retryCount >= maxRetryCount;
    }
}
