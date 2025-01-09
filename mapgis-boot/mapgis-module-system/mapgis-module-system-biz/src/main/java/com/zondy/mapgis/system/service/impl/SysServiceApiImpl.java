package com.zondy.mapgis.system.service.impl;

import com.zondy.mapgis.common.core.constant.ConfigConstants;
import com.zondy.mapgis.common.core.domain.R;
import com.zondy.mapgis.common.core.utils.JsonUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.meter.context.MetricContext;
import com.zondy.mapgis.common.security.utils.SecurityUtils;
import com.zondy.mapgis.system.api.ISysServiceApi;
import com.zondy.mapgis.system.api.domain.*;
import com.zondy.mapgis.system.api.model.LoginUser;
import com.zondy.mapgis.system.api.service.*;
import com.zondy.mapgis.system.domain.SysConfig;
import com.zondy.mapgis.system.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@Service("SysServiceApiImpl")
public class SysServiceApiImpl implements ISysServiceApi {

    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysAuthUserService authUserService;

    @Autowired
    private ISysPermissionService permissionService;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private ISysLogininforService logininforService;

    @Autowired
    private ISysOperLogService operLogService;

    @Autowired
    private ISysAuthConfigService authConfigService;

    @Autowired
    private MetricContext metricContext;

    @Autowired
    private ISysHttpAccessService httpAccessService;

    @Autowired
    private ISysRoleService roleService;

    @Autowired
    private ISysServerMonitorService sysServerMonitorService;

    @Autowired
    private ISysTenantService tenantService;

    @Autowired
    private ISysRegisteredUserService registeredUserService;

    @Override
    public R<LoginUser> getUserInfo(String username, String source) {
        SysUser sysUser = userService.selectUserByUserName(username);
        if (StringUtils.isNull(sysUser)) {
            return R.ok();
        }
        // 角色集合
        Set<String> roles = permissionService.getRolePermission(sysUser);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(sysUser);
        LoginUser sysUserVo = new LoginUser();
        sysUserVo.setUserId(sysUser.getUserId());
        sysUserVo.setUsername(sysUser.getUserName());
        sysUserVo.setUser(sysUser);
        sysUserVo.setRoles(roles);
        sysUserVo.setPermissions(permissions);
        SysTenant sysTenant = tenantService.selectSysTenantByTenantId(sysUser.getTenantId());
        sysUserVo.setTenantKey(sysTenant.getTenantKey());
        return R.ok(sysUserVo);
    }

    @Override
    public R<Boolean> registerUserInfo(SysUser sysUser, Boolean exemptCheck, String source) {
        String username = sysUser.getUserName();

        if (!userService.checkUserNameUnique(sysUser)) {
            return R.fail("保存用户'" + username + "'失败，注册账号已存在");
        }

        // 如果不是免审，需要先判断，是否需要审核，如果需要，就放入到注册用户审核列表中
        String strConfig = configService.selectConfigValueByKey(ConfigConstants.CONFIG_KEY_SECURITY_REGISTER);
        SysRegisterConfig sysRegisterConfig = JsonUtils.parseObject(strConfig, SysRegisterConfig.class);

        if (!exemptCheck && sysRegisterConfig.getEnabledCheck()) {
            if (!registeredUserService.checkUserNameUnique(sysUser)) {
                return R.fail("保存用户'" + username + "'失败，注册账号已存在");
            }

            boolean registerResult = registeredUserService.registerUser(sysUser);

            return R.ok(registerResult);
        }

        // 如果免审，就直接新增用户
        boolean registerResult = userService.registerUser(sysUser);

        if (registerResult) {
            Long userId = userService.selectUserByUserName(username).getUserId();

            if (StringUtils.isNotEmpty(sysUser.getRoleIds())) {
                userService.insertUserAuth(userId, sysUser.getRoleIds());
            }
            if (StringUtils.isNotEmpty(sysUser.getUserGroupIds())) {
                userService.insertUserAuthUserGroup(userId, sysUser.getUserGroupIds());
            }
        }
        return R.ok(registerResult);
    }

    @Override
    public R<Boolean> updateUserProfile(SysUser user, String source) {
        if (userService.updateUserProfile(user) > 0) {
            return R.ok();
        }
        return R.fail("修改个人信息异常，请联系管理员");
    }

    @Override
    public R<Boolean> saveLog(SysOperLog sysOperLog, String source) {
        if (operLogService.insertOperlog(sysOperLog) > 0) {
            return R.ok(true);
        } else {
            return R.fail("添加访问日志失败");
        }
    }

    @Override
    public R<Boolean> saveLogininfor(SysLogininfor sysLogininfor, String source) {
        if (logininforService.insertLogininfor(sysLogininfor) > 0) {
            return R.ok(true);
        } else {
            return R.fail("添加访问日志失败");
        }
    }

    @Override
    public R<List<SysAuthUser>> selectAuthUserList(SysAuthUser user, String source) {
        List<SysAuthUser> sysAuthUsers = authUserService.selectAuthUserList(user);

        return R.ok(sysAuthUsers);
    }

    @Override
    public R<SysUser> selectUserByAuthUuid(String uuid, String source) {
        SysUser sysUser = authUserService.selectUserByAuthUuid(uuid);

        return R.ok(sysUser);
    }

    @Override
    public R<Boolean> saveAuthUser(SysAuthUser authUser, String source) {
        if (authUserService.insertAuthUser(authUser) > 0) {
            return R.ok(true);
        } else {
            return R.fail("添加授权用户失败");
        }
    }

    @Override
    public R<Boolean> updateAuthUser(SysAuthUser authUser, String source) {
        if (authUserService.updateAuthUser(authUser) > 0) {
            return R.ok(true);
        } else {
            return R.fail("添加授权用户失败");
        }
    }

    @Override
    public R<String> selectConfigValueByKey(String configKey, String source) {
        return R.ok(configService.selectConfigValueByKey(configKey));
    }

    @Override
    public R<Boolean> updateConfig(SysSimpleConfig simpleConfig, String source) {
        SysConfig sysConfig = configService.selectConfigByKey(simpleConfig.getConfigKey());

        if (sysConfig != null) {
            sysConfig.setConfigValue(simpleConfig.getConfigValue());
            sysConfig.setUpdateBy(SecurityUtils.getUsername());

            if (configService.updateConfig(sysConfig) > 0) {
                return R.ok(true);
            }
        }

        return R.fail("更新配置失败");
    }

    @Override
    public R<SysAuthConfig> selectAuthConfigByType(String type, String source) {
        final SysAuthConfig sysAuthConfig = authConfigService.selectAuthConfigByType(type);

        return R.ok(sysAuthConfig);
    }

    @Override
    public R<Boolean> savePerformanceMonitorRecord(SysServerPerformanceData sysServerPerformanceData, String source) {
        metricContext.record(sysServerPerformanceData);

        return R.ok();
    }

    @Override
    public R<Boolean> saveAccessLog(SysHttpAccess httpAccess, String source) {
        if (httpAccessService.insertSysHttpAccess(httpAccess) > 0) {
            return R.ok(true);
        } else {
            return R.fail("添加HTTP访问日志失败");
        }
    }

    @Override
    public R<List<Long>> selectRolesByUserId(Long userId, String source) {
        return R.ok(roleService.selectRoleListByUserId(userId));
    }

    @Override
    public R<SysUser> getSysUserById(Long userId, String source) {
        return R.ok(userService.selectUserById(userId));
    }

    @Override
    public R<List<SysUser>> getUserList(SysUser sysUser, String source) {
        return R.ok(userService.selectUserList(sysUser));
    }

    @Override
    public R<Map<String, Object>> getMonitorInfo(String source) {
        return R.ok(sysServerMonitorService.getMonitorInfo());
    }

    @Override
    public R<Map<String, Object>> getMonitorInfoBetweenTime(String beginTime, String endTime, String source) {
        return R.ok(sysServerMonitorService.getMonitorInfoBetweenTime(beginTime, endTime));
    }

    @Override
    public R<SysTenant> getTenantInfo(Long tenantId, String source) {
        return R.ok(tenantService.selectSysTenantByTenantId(tenantId));
    }

    @Override
    public R<List<SysTenant>> getTenantList(SysTenant sysTenant, String source) {
        return R.ok(tenantService.selectSysTenantList(sysTenant));
    }

    @Override
    public R<Integer> insertTenant(SysTenant tenantInfo, String source) {
        return R.ok(tenantService.insertSysTenant(tenantInfo));
    }

    @Override
    public R<Integer> updateTenant(SysTenant tenantInfo, String source) {
        return R.ok(tenantService.updateSysTenant(tenantInfo));
    }

    @Override
    public R<Integer> deleteTenant(String tenantId, String source) {
        return R.ok(tenantService.deleteSysTenantByTenantIds(Arrays.stream(tenantId.split(",")).map(Long::parseLong).toArray(Long[]::new)));
    }
}
