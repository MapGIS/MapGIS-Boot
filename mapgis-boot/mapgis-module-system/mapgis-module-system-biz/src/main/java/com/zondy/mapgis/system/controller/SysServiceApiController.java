package com.zondy.mapgis.system.controller;

import com.zondy.mapgis.common.controllerprefix.annotation.ManagerRestController;
import com.zondy.mapgis.common.core.domain.R;
import com.zondy.mapgis.common.core.web.controller.BaseController;
import com.zondy.mapgis.common.security.annotation.InnerAuth;
import com.zondy.mapgis.system.api.ISysServiceApi;
import com.zondy.mapgis.system.api.domain.*;
import com.zondy.mapgis.system.api.model.LoginUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@ManagerRestController("/system/api")
public class SysServiceApiController extends BaseController {

    @Autowired
    @Qualifier("SysServiceApiImpl")
    private ISysServiceApi sysServiceApi;

    /**
     * 获取当前用户信息
     */
    @InnerAuth
    @GetMapping("/user/info/{username}")
    public R<LoginUser> getUserInfo(@PathVariable("username") String username) {
        return sysServiceApi.getUserInfo(username, "");
    }

    /**
     * 注册用户信息
     */
    @InnerAuth
    @PostMapping("/user/register")
    public R<Boolean> registerUserInfo(@RequestBody SysUser sysUser, @RequestParam("exemptCheck") Boolean exemptCheck) {
        return sysServiceApi.registerUserInfo(sysUser, exemptCheck, "");
    }

    /**
     * 修改用户信息
     */
    @InnerAuth
    @PostMapping("/user/profile")
    public R<Boolean> updateUserProfile(@RequestBody SysUser sysUser) {
        return sysServiceApi.updateUserProfile(sysUser, "");
    }

    /**
     * 添加访问日志
     */
    @InnerAuth
    @PostMapping("/logininfor")
    public R<Boolean> saveLogininfor(@RequestBody SysLogininfor sysLogininfor) {
        return sysServiceApi.saveLogininfor(sysLogininfor, "");
    }

    /**
     * 添加操作日志
     */
    @InnerAuth
    @PostMapping("/operlog")
    public R<Boolean> saveLog(@RequestBody SysOperLog sysOperLog) {
        return sysServiceApi.saveLog(sysOperLog, "");
    }

    /**
     * 获取授权用户列表
     */
    @InnerAuth
    @PostMapping("/authUser/list")
    public R<List<SysAuthUser>> selectAuthUserList(@RequestBody SysAuthUser user) {
        return sysServiceApi.selectAuthUserList(user, "");
    }

    /**
     * 根据uuid查询用户信息
     */
    @InnerAuth
    @GetMapping("/authUser/user")
    public R<SysUser> selectUserByAuthUuid(String uuid) {
        return sysServiceApi.selectUserByAuthUuid(uuid, "");
    }

    /**
     * 新增第三方授权信息
     */
    @InnerAuth
    @PostMapping("/authUser")
    public R<Boolean> saveAuthUser(@RequestBody SysAuthUser authUser) {
        return sysServiceApi.saveAuthUser(authUser, "");
    }

    /**
     * 更新第三方授权信息
     */
    @InnerAuth
    @PutMapping("/authUser")
    public R<Boolean> updateAuthUser(@RequestBody SysAuthUser authUser) {
        return sysServiceApi.updateAuthUser(authUser, "");
    }

    /**
     * 根据键名查询参数配置信息
     */
    @InnerAuth
    @GetMapping("/config/configKey/{configKey}")
    public R<String> selectConfigValueByKey(@PathVariable("configKey") String configKey) {
        return sysServiceApi.selectConfigValueByKey(configKey, "");
    }

    /**
     * 获取第三方登录配置列表
     *
     * @param type 第三方登录平台
     * @return 结果
     */
    @InnerAuth
    @GetMapping("/authConfig")
    public R<SysAuthConfig> selectAuthConfigByType(@RequestParam("type") String type) {
        return sysServiceApi.selectAuthConfigByType(type, "");
    }

    /**
     * 保存服务性能数据
     *
     * @param sysServerPerformanceData 服务性能数据
     * @return 结果
     */
    @InnerAuth
    @PostMapping("/monitor/serverPerformance")
    public R<Boolean> savePerformanceMonitorRecord(@RequestBody SysServerPerformanceData sysServerPerformanceData) {
        return sysServiceApi.savePerformanceMonitorRecord(sysServerPerformanceData, "");
    }

    /**
     * 保存HTTP访问记录
     *
     * @param httpAccess 访问实体
     * @return 结果
     */
    @InnerAuth
    @PostMapping("/assesslog")
    public R<Boolean> saveAccessLog(@RequestBody SysHttpAccess httpAccess) {
        return sysServiceApi.saveAccessLog(httpAccess, "");
    }

    /**
     * 获取指定用户的角色列表
     *
     * @param userId 用户id
     * @return 角色ID列表
     */
    @InnerAuth
    @GetMapping("/users/{userId}/roles")
    public R<List<Long>> selectRolesByUserId(@PathVariable("userId") Long userId) {
        return sysServiceApi.selectRolesByUserId(userId, "");
    }

    /**
     * 获取指定用户的详情
     *
     * @param userId 用户id
     * @return 用户的详情
     */
    @InnerAuth
    @GetMapping("/users/{userId}")
    public R<SysUser> getSysUserById(@PathVariable("userId") Long userId) {
        return sysServiceApi.getSysUserById(userId, "");
    }

    /**
     * 获取用户列表
     *
     * @param sysUser 查询条件
     * @return 用户列表
     */
    @InnerAuth
    @GetMapping("/users")
    R<List<SysUser>> getUserList(@RequestBody SysUser sysUser) {
        return sysServiceApi.getUserList(sysUser, "");
    }

    /**
     * 获取实时的监控信息
     *
     * @return 监控信息
     */
    @InnerAuth
    @GetMapping("/monitor/server")
    R<Map<String, Object>> getMonitorInfo() {
        return sysServiceApi.getMonitorInfo("");
    }

    /**
     * 获取指定时间周期内的监控信息
     *
     * @param beginTime 开始时间
     * @param endTime   结束时间
     * @return 监控信息
     */
    @InnerAuth
    @GetMapping("/monitor/server/range")
    R<Map<String, Object>> getMonitorInfoBetweenTime(@RequestParam("beginTime") String beginTime, @RequestParam("endTime") String endTime) {
        return sysServiceApi.getMonitorInfoBetweenTime(beginTime, endTime, "");
    }

    /**
     * 根据租户ID获取租户信息
     *
     * @param tenantId 租户ID
     * @return 租户信息
     */
    @InnerAuth
    @GetMapping("/tenant/{tenantId}")
    R<SysTenant> getTenantInfo(@PathVariable("tenantId") Long tenantId) {
        return sysServiceApi.getTenantInfo(tenantId, "");
    }

    /**
     * 获取所有租户信息
     *
     * @param sysTenant 查询条件
     * @return 所有租户信息
     */
    @InnerAuth
    @PostMapping("/tenant/list")
    R<List<SysTenant>> getTenantList(@RequestBody SysTenant sysTenant) {
        return sysServiceApi.getTenantList(sysTenant, "");
    }

    /**
     * 添加租户
     *
     * @param tenantInfo 租户信息
     * @return 租户信息
     */
    @InnerAuth
    @PostMapping("/tenant")
    R<Integer> insertTenant(@RequestBody SysTenant tenantInfo) {
        return sysServiceApi.insertTenant(tenantInfo, "");
    }

    /**
     * 根据租户ID获取租户信息
     *
     * @param tenantInfo 租户信息
     * @return 租户信息
     */
    @InnerAuth
    @PutMapping("/tenant")
    R<Integer> updateTenant(@RequestBody SysTenant tenantInfo) {
        return sysServiceApi.updateTenant(tenantInfo, "");
    }

    /**
     * 删除租户信息
     *
     * @param tenantId 租户ID，用逗号连接
     * @return 租户信息
     */
    @InnerAuth
    @DeleteMapping("/tenant/{tenantId}")
    R<Integer> deleteTenant(@PathVariable("tenantId") String tenantId) {
        return sysServiceApi.deleteTenant(tenantId, "");
    }
}
