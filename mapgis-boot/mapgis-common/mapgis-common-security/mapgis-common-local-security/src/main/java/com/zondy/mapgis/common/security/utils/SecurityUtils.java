package com.zondy.mapgis.common.security.utils;

import com.zondy.mapgis.common.cache.service.ICacheService;
import com.zondy.mapgis.common.core.constant.HttpStatus;
import com.zondy.mapgis.common.core.constant.SecurityConstants;
import com.zondy.mapgis.common.core.constant.UserConstants;
import com.zondy.mapgis.common.core.exception.ServiceException;
import com.zondy.mapgis.common.core.text.Convert;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.utils.spring.SpringUtils;
import com.zondy.mapgis.system.api.domain.SysRole;
import com.zondy.mapgis.system.api.model.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.PatternMatchUtils;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 安全服务工具类
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
public class SecurityUtils extends BaseSecurityUtils {

    /**
     * 设置租户ID
     *
     * @param tenantId 租户ID
     */
    public static void setTenantId(String tenantId) {
        com.zondy.mapgis.common.core.context.SecurityContextHolder.setTenantId(tenantId);
    }

    /**
     * 获取租户ID
     *
     * @return 租户ID
     */
    public static Long getTenantId() {
        // 按照临时租户ID、动态租户ID和常规租户ID优先级进行返回
        // 临时租户ID，用于临时切换到其他租户ID以执行特定请求，执行完毕后清除
        // 动态租户ID，用于系统管理员动态切换，全局使用，需要主动清除（默认在登录后获取用户信息时会做清除，也可在页面上主动点击清除）
        // 常规租户ID，来自于每次请求时，从登录用户信息中获取的租户ID，设置后，用于常规业务逻辑执行

        // 获取临时租户ID
        Long tenantId = com.zondy.mapgis.common.core.context.SecurityContextHolder.getTempTenantId();

        if (StringUtils.isNotNull(tenantId)) {
            return tenantId;
        }

        // 获取动态租户ID
        tenantId = getDynamicTenantId();

        if (StringUtils.isNotNull(tenantId)) {
            return tenantId;
        }

        // 获取常规租户ID
        return com.zondy.mapgis.common.core.context.SecurityContextHolder.getTenantId();
    }

    /**
     * 设置动态租户ID
     *
     * @param tenantId 租户ID
     */
    public static void setDynamicTenantId(String tenantId) {
        SpringUtils.getBean(ICacheService.class).setCacheObject(
                SecurityConstants.DETAILS_TENANT_ID + ":" + getUserId(), tenantId);
    }

    /**
     * 获取动态租户ID
     */
    public static Long getDynamicTenantId() {
        try {
            return Convert.toLong(
                    SpringUtils.getBean(ICacheService.class).getCacheObject(
                            SecurityConstants.DETAILS_TENANT_ID + ":" + getUserId()), null);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 清除动态租户ID设置
     */
    public static void clearDynamicTenantId() {
        SpringUtils.getBean(ICacheService.class).deleteObject(
                SecurityConstants.DETAILS_TENANT_ID + ":" + getUserId());
    }

    /**
     * 设置租户标识
     *
     * @param tenantKey 租户标识
     */
    public static void setTenantKey(String tenantKey) {
        com.zondy.mapgis.common.core.context.SecurityContextHolder.setTenantKey(tenantKey);
    }

    /**
     * 获取租户标识
     *
     * @return 租户标识
     */
    public static String getTenantKey() {
        return com.zondy.mapgis.common.core.context.SecurityContextHolder.getTenantKey();
    }

    /**
     * 是否为系统租户
     *
     * @return 系统租户
     */
    public static boolean isSystemTenant() {
        return getTenantId() != null && getTenantId() == UserConstants.DEFAULT_TENANT_ID;
    }

    /**
     * 获取用户ID
     */
    public static Long getUserId() {
        try {
            return getLoginUser().getUserId();
        } catch (Exception e) {
            throw new ServiceException("获取用户ID异常", HttpStatus.UNAUTHORIZED);
        }
    }

    /**
     * 获取部门ID
     */
    public static Long getDeptId() {
        try {
            return getLoginUser().getDeptId();
        } catch (Exception e) {
            throw new ServiceException("获取部门ID异常", HttpStatus.UNAUTHORIZED);
        }
    }

    /**
     * 获取用户账号
     */
    public static String getUsername() {
        try {
            return getLoginUser().getUsername();
        } catch (Exception e) {
            throw new ServiceException("获取用户账号异常", HttpStatus.UNAUTHORIZED);
        }
    }

    public static String optUsername() {
        try {
            return getUsername();
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * 获取用户
     */
    public static LoginUser getLoginUser() {
        try {
            return (LoginUser) getAuthentication().getPrincipal();
        } catch (Exception e) {
            throw new ServiceException("获取用户信息异常", HttpStatus.UNAUTHORIZED);
        }
    }

    /**
     * 获取Authentication
     */
    public static Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    /**
     * 验证用户是否具备某权限
     *
     * @param permission 权限字符串
     * @return 用户是否具备某权限
     */
    public static boolean hasPermi(String permission) {
        return hasPermi(getLoginUser().getPermissions(), permission);
    }

    /**
     * 判断是否包含权限
     *
     * @param authorities 权限列表
     * @param permission  权限字符串
     * @return 用户是否具备某权限
     */
    public static boolean hasPermi(Collection<String> authorities, String permission) {
        return authorities.stream().filter(StringUtils::hasText)
                .anyMatch(x -> SecurityConstants.ALL_PERMISSION.equals(x) || PatternMatchUtils.simpleMatch(x, permission));
    }

    /**
     * 验证用户是否拥有某个角色
     *
     * @param role 角色标识
     * @return 用户是否具备某角色
     */
    public static boolean hasRole(String role) {
        List<SysRole> roleList = getLoginUser().getUser().getAllRoles();
        Collection<String> roles = roleList.stream().map(SysRole::getRoleKey).collect(Collectors.toSet());
        return hasRole(roles, role);
    }

    /**
     * 判断是否包含角色
     *
     * @param roles 角色列表
     * @param role  角色
     * @return 用户是否具备某角色权限
     */
    public static boolean hasRole(Collection<String> roles, String role) {
        return roles.stream().filter(StringUtils::hasText)
                .anyMatch(x -> SecurityConstants.SUPER_ADMIN.equals(x) || PatternMatchUtils.simpleMatch(x, role));
    }
}
